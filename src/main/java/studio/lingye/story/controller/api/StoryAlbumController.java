package studio.lingye.story.controller.api;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import studio.lingye.story.model.request.*;
import studio.lingye.story.model.response.StoryAlbumResponse;
import studio.lingye.story.service.IStoryAlbumService;
import studio.lingye.story.util.ResponseResult;

import java.util.List;

@RestController
@RequestMapping("/api/story/album")
public class StoryAlbumController {

    @Autowired
    private IStoryAlbumService storyAlbumService;

    /**
     * 加载故事内的相册
     */
    @GetMapping("pageList")
    public ResponseResult<IPage<StoryAlbumResponse.DetailResponse>> pageList(StoryAlbumRequest.QueryRequest request) {
        return storyAlbumService.pageList(request);
    }

    /**
     * 加载故事内的相册
     */
    @GetMapping("getList")
    public ResponseResult<List<StoryAlbumResponse.DetailResponse>> getList(StoryAlbumRequest.QueryRequest request) {
        return storyAlbumService.getList(request);
    }

    /**
     * 发布相册
     */
    @PostMapping("save")
    public ResponseResult<Void> save(StoryAlbumRequest.SaveRequest request) {
        return storyAlbumService.save(request);
    }

        /**
     * 删除相册
     */
    @DeleteMapping("remove")
    public ResponseResult<Void> remove(StoryAlbumRequest.QueryRequest request) {
        return storyAlbumService.remove(request);
    }

    /**
     * 相册详情
     */
    @GetMapping("detail")
    public ResponseResult<StoryAlbumResponse.DetailResponse> detail(StoryAlbumRequest.QueryRequest request) {
        return storyAlbumService.detail(request);
    }

}
