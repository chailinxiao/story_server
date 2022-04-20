package studio.lingye.story.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Select;
import studio.lingye.story.model.po.StoryUser;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import studio.lingye.story.model.po.User;

import java.util.List;

/**
 * <p>
 * 故事成员表 Mapper 接口
 * </p>
 *
 * @author chailinxiao
 * @since 2022-03-20
 */
public interface StoryUserMapper extends BaseMapper<StoryUser> {

    @Select(" SELECT u.* " +
            " FROM story_user su left join user u on su.su_user_id = u.user_id " +
            " WHERE su.su_story_id = #{storyId} ")
    List<User> findUserListByStoryId(Long storyId);

    @Select(" SELECT u.* " +
            " FROM story_user su left join user u on su.su_user_id = u.user_id " +
            " WHERE su.su_story_id = #{storyId} ")
    IPage<User> pageUserListByStoryId(IPage<User> page, Long storyId);

}
