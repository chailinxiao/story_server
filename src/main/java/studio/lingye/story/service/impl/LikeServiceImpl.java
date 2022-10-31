package studio.lingye.story.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import studio.lingye.story.mapper.LikeMapper;
import studio.lingye.story.mapper.UserMapper;
import studio.lingye.story.model.po.Like;
import studio.lingye.story.model.po.User;
import studio.lingye.story.service.ILikeService;
import studio.lingye.story.service.IUserService;

/**
 * <p>
 * 用户信息表 服务实现类
 * </p>
 *
 * @author chailinxiao
 * @since 2022-01-17
 */
@Service
public class LikeServiceImpl extends ServiceImpl<LikeMapper, Like> implements ILikeService {

}
