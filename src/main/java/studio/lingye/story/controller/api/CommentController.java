package studio.lingye.story.controller.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import studio.lingye.story.service.ICommentService;

@RestController
@RequestMapping("api/comment")
public class CommentController {

    @Autowired
    private ICommentService commentService;



}
