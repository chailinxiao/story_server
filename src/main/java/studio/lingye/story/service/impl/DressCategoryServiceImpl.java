package studio.lingye.story.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import studio.lingye.story.converter.DressCategoryConverter;
import studio.lingye.story.converter.DressConverter;
import studio.lingye.story.mapper.DressCategoryMapper;
import studio.lingye.story.model.po.Dress;
import studio.lingye.story.model.po.DressCategory;
import studio.lingye.story.model.request.DressCategoryRequest;
import studio.lingye.story.model.response.DressCategoryResponse;
import studio.lingye.story.model.response.DressResponse;
import studio.lingye.story.service.IDressCategoryService;
import studio.lingye.story.service.IDressService;
import studio.lingye.story.util.ResponseResult;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DressCategoryServiceImpl extends ServiceImpl<DressCategoryMapper, DressCategory> implements IDressCategoryService {

    @Autowired
    private IDressService dressService;

    @Autowired
    private DressCategoryConverter dressCategoryConverter;

    @Autowired
    private DressConverter dressConverter;

    @Override
    public ResponseResult<List<DressCategoryResponse.DetailResponse>> getList(DressCategoryRequest.QueryRequest request) {
        QueryWrapper<DressCategory> queryWrapper = buildQueryWrapper(request);
        queryWrapper.lambda().orderByAsc(DressCategory::getDcId);
        List<DressCategory> list = this.list(queryWrapper);
        // 查询装扮
        QueryWrapper<Dress> dressQueryWrapper = new QueryWrapper<>();
        List<Dress> dressList = dressService.list(dressQueryWrapper);
        Map<Long, List<Dress>> dressMap = dressList.stream().collect(Collectors.groupingBy(Dress::getDressCategoryId));
        // 组装返回
        List<DressCategoryResponse.DetailResponse> detailResponses = new ArrayList<>();
        list.forEach(e -> {
            DressCategoryResponse.DetailResponse detailResponse = dressCategoryConverter.entity2DetailResponse(e);
            List<Dress> dList = dressMap.get(e.getDcId());
            List<DressResponse.DetailResponse> dResponseList = dressConverter.entity2DetailResponseList(dList);
            detailResponse.setDressList(dResponseList);
            detailResponses.add(detailResponse);
        });
        return ResponseResult.success(detailResponses);
    }

    private QueryWrapper<DressCategory> buildQueryWrapper(DressCategoryRequest.QueryRequest request) {
        QueryWrapper<DressCategory> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DressCategory::getDcType, request.getDcType());
        return queryWrapper;
    }

}
