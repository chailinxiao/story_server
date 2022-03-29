package studio.lingye.story.service.impl;

import studio.lingye.story.model.po.Feedback;
import studio.lingye.story.mapper.FeedbackMapper;
import studio.lingye.story.service.IFeedbackService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 用户反馈表 服务实现类
 * </p>
 *
 * @author chailinxiao
 * @since 2022-03-29
 */
@Service
public class FeedbackServiceImpl extends ServiceImpl<FeedbackMapper, Feedback> implements IFeedbackService {

}
