package studio.lingye.story.service;

import com.baomidou.mybatisplus.extension.service.IService;
import studio.lingye.story.model.po.Category;
import studio.lingye.story.model.request.CategoryRequest;
import studio.lingye.story.model.response.CategoryResponse;
import studio.lingye.story.util.ResponseResult;

import java.util.List;

public interface ICategoryService extends IService<Category> {

    /**
     * 查询 树结构
     * @param request
     * @return
     */
    ResponseResult<List<CategoryResponse.DetailResponse>> treeList(CategoryRequest.QueryRequest request);

}
