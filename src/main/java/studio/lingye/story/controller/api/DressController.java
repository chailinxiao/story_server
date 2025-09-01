package studio.lingye.story.controller.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import studio.lingye.story.model.request.DressRequest;
import studio.lingye.story.model.response.DressResponse;
import studio.lingye.story.service.IDressService;
import studio.lingye.story.util.ResponseResult;

import java.util.List;

@RestController
@RequestMapping("api/dress")
public class DressController {

    @Autowired
    private IDressService dressService;

    /**
     * 加载更多事件
     * @param request
     * @return
     */
    @GetMapping("getList")
    public ResponseResult<List<DressResponse.DetailResponse>> getList(DressRequest.QueryRequest request) {
        return dressService.getList(request);
    }

}
