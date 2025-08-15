package studio.lingye.story.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import studio.lingye.story.converter.StoryAlbumConverter;
import studio.lingye.story.converter.StoryAlbumPhotoConverter;
import studio.lingye.story.mapper.StoryAlbumMapper;
import studio.lingye.story.model.po.*;
import studio.lingye.story.model.request.StoryAlbumPhotoRequest;
import studio.lingye.story.model.request.StoryAlbumRequest;
import studio.lingye.story.model.response.StoryAlbumPhotoResponse;
import studio.lingye.story.model.response.StoryAlbumResponse;
import studio.lingye.story.service.*;
import studio.lingye.story.util.ResponseResult;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 故事信息表 服务实现类
 * </p>
 *
 * @author chailinxiao
 * @since 2022-03-20
 */
@Service
public class StoryAlbumServiceImpl extends ServiceImpl<StoryAlbumMapper, StoryAlbum> implements IStoryAlbumService {

    @Autowired
    private StoryAlbumConverter storyAlbumConverter;

    @Autowired
    private IStoryAlbumPhotoService storyAlbumPhotoService;

    @Autowired
    private IStoryScheduleService storyScheduleService;

    @Autowired
    private IStoryService storyService;

    @Autowired
    private ILabelService labelService;

    @Autowired
    private StoryAlbumPhotoConverter storyAlbumPhotoConverter;

    @Override
    public ResponseResult<IPage<StoryAlbumResponse.DetailResponse>> pageList(StoryAlbumRequest.QueryRequest request) {
        QueryWrapper<StoryAlbum> queryWrapper = buildQueryWrapper(request);
        IPage<StoryAlbum> page = this.page(new Page<>(request.getPageNum(), request.getPageSize()), queryWrapper);
        List<StoryAlbumResponse.DetailResponse> detailResponseList = toDetailResponseList(page.getRecords());
        Map<Long, StoryAlbumResponse.DetailResponse> collect = detailResponseList.stream().collect(Collectors.toMap(StoryAlbumResponse.DetailResponse::getSaId, k -> k));
        IPage<StoryAlbumResponse.DetailResponse> convert = page.convert(storySchedule -> {
            return collect.get(storySchedule.getSaId());
        });
        return ResponseResult.success(convert);
    }

    @Override
    public ResponseResult<List<StoryAlbumResponse.DetailResponse>> getList(StoryAlbumRequest.QueryRequest request) {
        QueryWrapper<StoryAlbum> queryWrapper = buildQueryWrapper(request);
        List<StoryAlbum> storyAlbumList = this.list(queryWrapper);
        return ResponseResult.success(toDetailResponseList(storyAlbumList));
    }

    @Override
    @Transactional
    public ResponseResult<Void> save(StoryAlbumRequest.SaveRequest request) {
        StoryAlbum storyAlbum = storyAlbumConverter.saveRequest2Entity(request);
        if (storyAlbum.getSaStoryScheduleId() == null) {
            Story story = storyService.getById(request.getSaStoryId());
            StorySchedule storySchedule = new StorySchedule();
            storySchedule.setSsStoryId(story.getStoryId());
            storySchedule.setSsTitle(story.getStoryName());
            storyScheduleService.save(storySchedule);
            storyAlbum.setSaStoryScheduleId(storySchedule.getSsId());
        }
        this.saveOrUpdate(storyAlbum);
        List<StoryAlbumPhotoRequest.SaveRequest> photoList = JSON.parseArray(request.getSpaListStr(), StoryAlbumPhotoRequest.SaveRequest.class);
        List<StoryAlbumPhoto> storyAlbumPhotoList = new ArrayList<>();
        photoList.forEach(e -> {
            StoryAlbumPhoto sap = storyAlbumPhotoConverter.saveRequest2Entity(e);
            sap.setSapStoryId(request.getSaStoryId());
            sap.setSapSaId(storyAlbum.getSaId());
            storyAlbumPhotoList.add(sap);
        });
        if (request.getSaId() != null) {
            QueryWrapper<StoryAlbumPhoto> sapRemoveQueryWrapper = new QueryWrapper<>();
            sapRemoveQueryWrapper.lambda().eq(StoryAlbumPhoto::getSapSaId, request.getSaId());
            storyAlbumPhotoService.remove(sapRemoveQueryWrapper);
        }
        storyAlbumPhotoService.saveBatch(storyAlbumPhotoList);
        return ResponseResult.success();
    }

    @Override
    public ResponseResult<Void> remove(StoryAlbumRequest.QueryRequest request) {
        this.removeById(request.getSaId());
        return ResponseResult.success();
    }

    @Override
    public ResponseResult<StoryAlbumResponse.DetailResponse> detail(StoryAlbumRequest.QueryRequest request) {
        StoryAlbum storyAlbum = this.getById(request.getSaId());
        StoryAlbumResponse.DetailResponse storyAlbumResponse = storyAlbumConverter.entity2DetailResponse(storyAlbum);

        QueryWrapper<StoryAlbumPhoto> sapQueryWrapper = new QueryWrapper<>();
        sapQueryWrapper.lambda().eq(StoryAlbumPhoto::getSapSaId, request.getSaId());
        List<StoryAlbumPhoto> list = storyAlbumPhotoService.list(sapQueryWrapper);
        List<StoryAlbumPhotoResponse.DetailResponse> detailResponses = storyAlbumPhotoConverter.entity2DetailResponseList(list);
        storyAlbumResponse.setSapList(detailResponses);
        return ResponseResult.success(storyAlbumResponse);
    }

    private List<StoryAlbumResponse.DetailResponse> toDetailResponseList(List<StoryAlbum> storyAlbumList) {
        Set<Long> labelIdSet = new HashSet<>();
        Set<Long> saIdSet = new HashSet<>();
        storyAlbumList.forEach(e -> {
            labelIdSet.add(e.getSaLabel());
            saIdSet.add(e.getSaId());
        });
        Map<Long, Label> labelMap ;
        if (CollUtil.isNotEmpty(labelIdSet)) {
            QueryWrapper<Label> labelQueryWrapper = new QueryWrapper<>();
            labelQueryWrapper.lambda().in(Label::getLabelId, labelIdSet);
            List<Label> labelList = labelService.list(labelQueryWrapper);
            labelMap = labelList.stream().collect(Collectors.toMap(Label::getLabelId, Function.identity()));
        } else {
            labelMap = new HashMap<>();
        }

        Map<Long, List<StoryAlbumPhoto>> photoMap;
        if (CollUtil.isNotEmpty(saIdSet)) {
            QueryWrapper<StoryAlbumPhoto> sapQueryWrapper = new QueryWrapper<>();
            sapQueryWrapper.lambda().in(StoryAlbumPhoto::getSapSaId, saIdSet);
            List<StoryAlbumPhoto> list = storyAlbumPhotoService.list(sapQueryWrapper);
            photoMap = list.stream().collect(Collectors.groupingBy(StoryAlbumPhoto::getSapSaId));
        } else {
            photoMap = new HashMap<>();
        }
        List<StoryAlbumResponse.DetailResponse> detailResponseList = new ArrayList<>();
        storyAlbumList.forEach(storySchedule -> {
            StoryAlbumResponse.DetailResponse detailResponse = storyAlbumConverter.entity2DetailResponse(storySchedule);
            Label label = labelMap.get(storySchedule.getSaLabel());
            if (label != null) {
                detailResponse.setLabelName(label.getLabelName());
            }
            List<StoryAlbumPhoto> storyAlbumPhotos = photoMap.getOrDefault(storySchedule.getSaId(), new ArrayList<>());
            List<StoryAlbumPhotoResponse.DetailResponse> detailResponses = storyAlbumPhotoConverter.entity2DetailResponseList(storyAlbumPhotos);
            detailResponse.setSaPhotoCount(storyAlbumPhotos.size());
            detailResponse.setSapList(detailResponses);
            detailResponseList.add(detailResponse) ;
        });
        return detailResponseList;
    }

    private QueryWrapper<StoryAlbum> buildQueryWrapper(StoryAlbumRequest.QueryRequest request) {
        QueryWrapper<StoryAlbum> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StoryAlbum::getSaStoryId, request.getSaStoryId());
        queryWrapper.lambda().eq(request.getSaStoryScheduleId() != null, StoryAlbum::getSaStoryScheduleId, request.getSaStoryScheduleId());
        return queryWrapper;
    }
}
