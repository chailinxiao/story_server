package studio.lingye.story.model.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * <p>
 * 故事-相册表
 * </p>
 *
 * @author chailinxiao
 * @since 2022-02-16
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class Album extends Model {

    private static final long serialVersionUID = 1L;

    /**
     * 相册ID
     */
    @TableId(value = "album_id", type = IdType.AUTO)
    private Long albumId;

    /**
     * 相册故事ID
     */
    private Long albumStoryId;

    /**
     * 用户ID
     */
    private Long albumUserId;

    /**
     * 相册标题
     */
    private String albumTitle;

    /**
     * 相册图片列表
     */
    private String albumImg;

    /**
     * 开始时间
     */
    private LocalDateTime albumBeginTime;

    /**
     * 创建时间
     */
    private LocalDateTime albumCreateTime;

    /**
     * 更新时间
     */
    private LocalDateTime albumUpdateTime;

}
