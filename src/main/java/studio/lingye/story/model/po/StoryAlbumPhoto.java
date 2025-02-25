package studio.lingye.story.model.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.po.base.BaseEntity;

import java.time.LocalDateTime;

/**
 * 相册照片
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class StoryAlbumPhoto extends BaseEntity {

    /**
     * ID
     */
    @TableId(value = "sap_id", type = IdType.AUTO)
    private Long sapId;

    /**
     * 故事ID
     */
    private Long sapStoryId;

    /**
     * 故事相册ID
     */
    private Long sapSaId;

    /**
     * 照片URL
     */
    private String sapUrl;

    /**
     * 照片缩略图
     */
    private String sapThumbnail;

    /**
     * 照片宽度
     */
    private Integer sapWidth;

    /**
     * 照片高度
     */
    private Integer sapHeight;

    /**
     * 照片大小
     */
    private Integer sapSize;

    /**
     * 创建时间
     */
    private LocalDateTime sapCreateTime;

    /**
     * 更新时间
     */
    private LocalDateTime sapUpdateTime;

}
