package studio.lingye.story.model.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.po.base.BaseEntity;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
public class StorySchedule extends BaseEntity {

    /**
     * ID
     */
    @TableId(value = "ss_id", type = IdType.AUTO)
    private Long ssId;

    /**
     * 故事ID
     */
    private Long ssStoryId;

    /**
     * 相册标题
     */
    private String ssTitle;

    /**
     * 创建时间
     */
    private LocalDateTime ssCreateTime;

    /**
     * 更新时间
     */
    private LocalDateTime ssUpdateTime;

}
