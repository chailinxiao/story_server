package studio.lingye.story.model.bo;

import lombok.Data;

@Data
public class ImageBo {

    private Long id;

    private String url;

    private String thumbnail;

    private Integer width;

    private Integer height;

    private Integer size;

}
