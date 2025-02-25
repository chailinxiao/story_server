package studio.lingye.story.model.response;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import studio.lingye.story.model.bo.ImageBo;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class StoryAlbumResponse {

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
     * 相册标题
     */
    private String saTitle;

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

    /**
     * 相片列表
     */
    private List<ImageBo> photoList;

}
