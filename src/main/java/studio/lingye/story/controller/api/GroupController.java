package studio.lingye.story.controller.api;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import studio.lingye.story.model.request.GroupRequest;
import studio.lingye.story.model.response.GroupResponse;
import studio.lingye.story.service.IGroupService;
import studio.lingye.story.util.ResponseResult;

@RestController
@RequestMapping("api/group")
public class GroupController {

    @Autowired
    private IGroupService groupService;

    /**
     * 加载更多事件
     * @param request
     * @return
     */
    @GetMapping("pageList")
    public ResponseResult<IPage<GroupResponse.DetailResponse>> pageList(GroupRequest.QueryRequest request) {
        return groupService.pageList(request);
    }

    /**
     * 保存事件行程
     * @param request
     * @return
     */
    @PostMapping("save")
    public ResponseResult<Void> save(GroupRequest.SaveRequest request) {
        return groupService.saveGroup(request);
    }

    /**
     * 删除事件行程
     */
    @DeleteMapping("remove")
    public ResponseResult<Void> remove(GroupRequest.QueryRequest request) {
        return groupService.removeGroup(request);
    }

}
