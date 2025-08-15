package studio.lingye.story.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import studio.lingye.story.model.po.Category;
import studio.lingye.story.model.request.CategoryRequest;
import studio.lingye.story.model.response.CategoryResponse;
import studio.lingye.story.util.ResponseResult;

public interface ICategoryService extends IService<Category> {

    /**
     * 分页查询
     * @param request
     * @return
     */
    ResponseResult<IPage<CategoryResponse.DetailResponse>> pageList(CategoryRequest.QueryRequest request);

    /**
     * 保存事件行程
     * @param saveRequest
     * @return
     */
    ResponseResult<Void> saveCategory(CategoryRequest.SaveRequest saveRequest);

    /**
     * 删除
     * @param queryRequest
     * @return
     */
    ResponseResult<Void> removeCategory(CategoryRequest.QueryRequest queryRequest);
}
