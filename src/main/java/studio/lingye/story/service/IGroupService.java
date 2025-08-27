package studio.lingye.story.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import studio.lingye.story.model.po.Group;
import studio.lingye.story.model.request.GroupRequest;
import studio.lingye.story.model.response.GroupResponse;
import studio.lingye.story.util.ResponseResult;

public interface IGroupService extends IService<Group> {
    /**
     * 分页查询
     * @param request
     * @return
     */
    ResponseResult<IPage<GroupResponse.DetailResponse>> pageList(GroupRequest.QueryRequest request);

    /**
     * 保存事件行程
     * @param saveRequest
     * @return
     */
    ResponseResult<Void> saveGroup(GroupRequest.SaveRequest saveRequest);

    /**
     * 删除
     * @param queryRequest
     * @return
     */
    ResponseResult<Void> removeGroup(GroupRequest.QueryRequest queryRequest);
}
