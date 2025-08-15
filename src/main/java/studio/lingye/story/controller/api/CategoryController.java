package studio.lingye.story.controller.api;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import studio.lingye.story.model.request.CategoryRequest;
import studio.lingye.story.model.response.CategoryResponse;
import studio.lingye.story.service.ICategoryService;
import studio.lingye.story.util.ResponseResult;

@RestController
@RequestMapping("api/category")
public class CategoryController {

    @Autowired
    private ICategoryService categoryService;

    /**
     * 加载更多事件
     * @param request
     * @return
     */
    @GetMapping("pageList")
    public ResponseResult<IPage<CategoryResponse.DetailResponse>> pageList(CategoryRequest.QueryRequest request) {
        return categoryService.pageList(request);
    }

    /**
     * 保存事件行程
     * @param request
     * @return
     */
    @PostMapping("save")
    public ResponseResult<Void> save(CategoryRequest.SaveRequest request) {
        return categoryService.saveCategory(request);
    }

    /**
     * 删除事件行程
     */
    @DeleteMapping("remove")
    public ResponseResult<Void> remove(CategoryRequest.QueryRequest request) {
        return categoryService.removeCategory(request);
    }

}
