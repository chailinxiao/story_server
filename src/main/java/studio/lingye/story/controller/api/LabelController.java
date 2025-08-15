package studio.lingye.story.controller.api;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import studio.lingye.story.model.request.LabelRequest;
import studio.lingye.story.model.response.LabelResponse;
import studio.lingye.story.service.ILabelService;
import studio.lingye.story.util.ResponseResult;

@RestController
@RequestMapping("api/label")
public class LabelController {

    @Autowired
    private ILabelService labelService;

    /**
     * 加载更多事件
     * @param request
     * @return
     */
    @GetMapping("pageList")
    public ResponseResult<IPage<LabelResponse.DetailResponse>> pageList(LabelRequest.QueryRequest request) {
        return labelService.pageList(request);
    }

    /**
     * 保存事件行程
     * @param request
     * @return
     */
    @PostMapping("save")
    public ResponseResult<Void> save(LabelRequest.SaveRequest request) {
        return labelService.saveLabel(request);
    }

    /**
     * 删除事件行程
     */
    @DeleteMapping("remove")
    public ResponseResult<Void> remove(LabelRequest.QueryRequest request) {
        return labelService.removeLabel(request);
    }
}
