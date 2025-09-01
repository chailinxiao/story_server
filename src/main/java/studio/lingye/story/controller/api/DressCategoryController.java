package studio.lingye.story.controller.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import studio.lingye.story.model.request.DressCategoryRequest;
import studio.lingye.story.model.response.DressCategoryResponse;
import studio.lingye.story.service.IDressCategoryService;
import studio.lingye.story.util.ResponseResult;

import java.util.List;

@RestController
@RequestMapping("api/dress/category")
public class DressCategoryController {

    @Autowired
    private IDressCategoryService dressCategoryService;

    /**
     * 加载更多事件
     * @param request
     * @return
     */
    @GetMapping("getList")
    public ResponseResult<List<DressCategoryResponse.DetailResponse>> getList(DressCategoryRequest.QueryRequest request) {
        return dressCategoryService.getList(request);
    }

}
