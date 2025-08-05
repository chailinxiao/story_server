package studio.lingye.story.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import studio.lingye.story.model.po.StoryAlbum;
import studio.lingye.story.model.request.StoryAlbumRequest;
import studio.lingye.story.model.request.StoryScheduleRequest;
import studio.lingye.story.model.response.StoryAlbumResponse;
import studio.lingye.story.model.response.StoryScheduleResponse;
import studio.lingye.story.util.ResponseResult;

import java.util.List;

public interface IStoryAlbumService extends IService<StoryAlbum> {

    /**
     * 分页查询
     * @param queryRequest
     * @return
     */
    ResponseResult<IPage<StoryAlbumResponse.DetailResponse>> pageList(StoryAlbumRequest.QueryRequest queryRequest);

    /**
     * 查询列表
     * @param queryRequest
     * @return
     */
    ResponseResult<List<StoryAlbumResponse.DetailResponse>> getList(StoryAlbumRequest.QueryRequest queryRequest);

    /**
     * 保存
     * @param request
     * @return
     */
    ResponseResult<Void> save(StoryAlbumRequest.SaveRequest request);

    /**
     * 删除
     * @param request
     * @return
     */
    ResponseResult<Void> remove(StoryAlbumRequest.QueryRequest request);

    /**
     * 详情
     * @param request
     * @return
     */
    ResponseResult<StoryAlbumResponse.DetailResponse> detail(StoryAlbumRequest.QueryRequest request);
}
