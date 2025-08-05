package studio.lingye.story.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import studio.lingye.story.model.po.StorySchedule;
import studio.lingye.story.model.request.StoryScheduleRequest;
import studio.lingye.story.model.response.StoryScheduleResponse;
import studio.lingye.story.util.ResponseResult;

import java.util.List;

public interface IStoryScheduleService extends IService<StorySchedule> {

    /**
     * 分页查询
     * @param queryRequest
     * @return
     */
    ResponseResult<IPage<StoryScheduleResponse.DetailResponse>> pageList(StoryScheduleRequest.QueryRequest queryRequest);

    /**
     * 查询列表
     * @param queryRequest
     * @return
     */
    ResponseResult<List<StoryScheduleResponse.DetailResponse>> getList(StoryScheduleRequest.QueryRequest queryRequest);

    /**
     * 保存事件行程
     * @param saveRequest
     * @return
     */
    ResponseResult<Void> saveStorySchedule(StoryScheduleRequest.SaveRequest saveRequest);

    /**
     * 删除
     * @param queryRequest
     * @return
     */
    ResponseResult<Void> removeStorySchedule(StoryScheduleRequest.QueryRequest queryRequest);

}
