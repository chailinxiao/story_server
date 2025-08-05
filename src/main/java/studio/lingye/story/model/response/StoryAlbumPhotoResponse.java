package studio.lingye.story.model.response;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import studio.lingye.story.model.bo.ImageBo;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class StoryAlbumPhotoResponse {

    @Data
    public static class DetailResponse {

        /**
         * ID
         */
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

    }

}
