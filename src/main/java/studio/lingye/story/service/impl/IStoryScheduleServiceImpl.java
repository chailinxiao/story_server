package studio.lingye.story.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import studio.lingye.story.converter.StoryScheduleConverter;
import studio.lingye.story.mapper.StoryScheduleMapper;
import studio.lingye.story.model.po.StorySchedule;
import studio.lingye.story.model.request.StoryScheduleRequest;
import studio.lingye.story.model.response.StoryScheduleResponse;
import studio.lingye.story.service.IStoryScheduleService;
import studio.lingye.story.util.ResponseResult;

import java.util.List;

@Service
public class IStoryScheduleServiceImpl extends ServiceImpl<StoryScheduleMapper, StorySchedule> implements IStoryScheduleService {

    @Autowired
    private StoryScheduleConverter storyScheduleConverter;

    @Override
    public ResponseResult<IPage<StoryScheduleResponse.DetailResponse>> pageList(StoryScheduleRequest.QueryRequest request) {
        QueryWrapper<StorySchedule> queryWrapper = buildQueryWrapper(request);
        IPage<StorySchedule> page = this.page(new Page<>(request.getPageNum(), request.getPageSize()), queryWrapper);
        IPage<StoryScheduleResponse.DetailResponse> convert = page.convert(storySchedule -> {
            return storyScheduleConverter.entity2DetailResponse(storySchedule);
        });
        return ResponseResult.success(convert);
    }

    @Override
    public ResponseResult<List<StoryScheduleResponse.DetailResponse>> getList(StoryScheduleRequest.QueryRequest request) {
        QueryWrapper<StorySchedule> queryWrapper = buildQueryWrapper(request);
        List<StorySchedule> list = this.list(queryWrapper);
        List<StoryScheduleResponse.DetailResponse> detailResponses = storyScheduleConverter.entity2DetailResponseList(list);
        return ResponseResult.success(detailResponses);
    }

    @Override
    @Transactional
    public ResponseResult<Void> saveStorySchedule(StoryScheduleRequest.SaveRequest request) {
        StorySchedule storySchedule = storyScheduleConverter.saveRequest2Entity(request);
        this.saveOrUpdate(storySchedule);
        return ResponseResult.success();
    }

    @Override
    public ResponseResult<Void> removeStorySchedule(StoryScheduleRequest.QueryRequest request) {
        QueryWrapper<StorySchedule> queryWrapper = buildQueryWrapper(request);
        this.remove(queryWrapper);
        return ResponseResult.success();
    }

    private QueryWrapper<StorySchedule> buildQueryWrapper(StoryScheduleRequest.QueryRequest request) {
        QueryWrapper<StorySchedule> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(request.getSsId() != null, StorySchedule::getSsId, request.getSsId());
        queryWrapper.lambda().eq(StorySchedule::getSsStoryId, request.getSsStoryId());
        return queryWrapper;
    }

}
