package studio.lingye.story.model.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.po.base.BaseEntity;

import java.time.LocalDateTime;

/**
 * 故事相册
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class StoryAlbum extends BaseEntity {

    /**
     * ID
     */
    @TableId(value = "sa_id", type = IdType.AUTO)
    private Long saId;

    /**
     * 故事ID
     */
    private Long saStoryId;

    /**
     * 安排ID
     */
    private Long saStoryScheduleId;

    /**
     * 相册标题
     */
    private String saTitle;

    /**
     * 描述
     */
    private String saDesc;

    /**
     * 描述
     */
    private String saLabel;

    /**
     * 相册封面
     */
    private String saCover;

    /**
     * 相册中照片数量
     */
    private Integer saPhotoCount;

    /**
     * 创建时间
     */
    private LocalDateTime saCreateTime;

    /**
     * 更新时间
     */
    private LocalDateTime saUpdateTime;

}
