package studio.lingye.story.model.request;

import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.request.base.BaseRequest;

public class StoryAlbumPhotoRequest {

    @Data
    @EqualsAndHashCode(callSuper = true)
    public static class SaveRequest extends BaseRequest {

        private Long sapId;

        private Long sapStoryId;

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
