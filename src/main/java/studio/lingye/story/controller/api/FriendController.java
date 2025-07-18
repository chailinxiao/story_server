package studio.lingye.story.controller.api;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import studio.lingye.story.model.request.FriendRequest;
import studio.lingye.story.model.response.FriendResponse;
import studio.lingye.story.service.IFriendService;
import studio.lingye.story.util.ResponseResult;

@RestController
@RequestMapping("api/friend")
public class FriendController {

    @Autowired
    private IFriendService friendService;

    /**
     * 加载更多事件
     * @param request
     * @return
     */
    @GetMapping("getPageList")
    public ResponseResult<IPage<FriendResponse.DetailResponse>> getPageList(FriendRequest.QueryRequest request) {
        return friendService.getPageList(request);
    }

}
