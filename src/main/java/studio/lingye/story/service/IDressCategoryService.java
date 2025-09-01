package studio.lingye.story.service;

import com.baomidou.mybatisplus.extension.service.IService;
import studio.lingye.story.model.po.DressCategory;
import studio.lingye.story.model.request.DressCategoryRequest;
import studio.lingye.story.model.response.DressCategoryResponse;
import studio.lingye.story.util.ResponseResult;

import java.util.List;

public interface IDressCategoryService extends IService<DressCategory> {

    /**
     * 查询分类
     * @param request
     * @return
     */
    ResponseResult<List<DressCategoryResponse.DetailResponse>> getList(DressCategoryRequest.QueryRequest request);

}
