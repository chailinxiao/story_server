package studio.lingye.story.model.request.base;

import lombok.Getter;
import lombok.Setter;

@Setter
public class BasePageRequest extends BaseRequest {

    private Integer pageNum;

    private Integer pageSize;

    @Getter
    private Long lastId;

    public Integer getPageNum() {
        if (pageNum == null) {
            return 1;
        }
        return pageNum;
    }

    public Integer getPageSize() {
        if (pageSize == null) {
            return 1;
        }
        return pageSize;
    }

}
