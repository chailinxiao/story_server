package studio.lingye.story.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import studio.lingye.story.converter.DressConverter;
import studio.lingye.story.mapper.DressMapper;
import studio.lingye.story.model.po.Dress;
import studio.lingye.story.model.request.DressRequest;
import studio.lingye.story.model.response.DressResponse;
import studio.lingye.story.service.IDressService;
import studio.lingye.story.util.ResponseResult;

import java.util.List;

@Service
public class DressServiceImpl extends ServiceImpl<DressMapper, Dress> implements IDressService {

    @Autowired
    private DressConverter dressConverter;

    @Override
    public ResponseResult<List<DressResponse.DetailResponse>> getList(DressRequest.QueryRequest request) {
        QueryWrapper<Dress> queryWrapper = buildQueryWrapper(request);
        queryWrapper.lambda().orderByDesc(Dress::getDressId);
        List<Dress> list = this.list(queryWrapper);
        List<DressResponse.DetailResponse> detailResponses = dressConverter.entity2DetailResponseList(list);
        return ResponseResult.success(detailResponses);
    }

    private QueryWrapper<Dress> buildQueryWrapper(DressRequest.QueryRequest request) {
        QueryWrapper<Dress> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Dress::getDressCategoryId, request.getDressCategoryId());
        return queryWrapper;
    }
}
