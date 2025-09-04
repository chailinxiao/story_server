package studio.lingye.story.controller.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import studio.lingye.story.model.request.CategoryRequest;
import studio.lingye.story.model.response.CategoryResponse;
import studio.lingye.story.service.ICategoryService;
import studio.lingye.story.util.ResponseResult;

import java.util.List;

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
    @GetMapping("treeList")
    public ResponseResult<List<CategoryResponse.DetailResponse>> treeList(CategoryRequest.QueryRequest request) {
        return categoryService.treeList(request);
    }


}
