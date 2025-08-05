package studio.lingye.story.model.response;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class StoryAlbumResponse {

    @Data
    public static class DetailResponse {

        /**
         * ID
         */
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

        /**
         * 相片列表
         */
        private List<StoryAlbumPhotoResponse.DetailResponse> sapList;

    }

}
