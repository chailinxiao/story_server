package studio.lingye.story.service;

import com.baomidou.mybatisplus.extension.service.IService;
import studio.lingye.story.model.po.Dress;
import studio.lingye.story.model.request.DressRequest;
import studio.lingye.story.model.response.DressResponse;
import studio.lingye.story.util.ResponseResult;

import java.util.List;

public interface IDressService extends IService<Dress> {

    ResponseResult<List<DressResponse.DetailResponse>> getList(DressRequest.QueryRequest request);

}
