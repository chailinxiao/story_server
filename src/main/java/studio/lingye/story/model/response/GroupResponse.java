package studio.lingye.story.model.response;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

public class GroupResponse {

    @Data
    @ApiModel("分组")
    public static class DetailResponse {

        @ApiModelProperty("ID")
        private Long groupId;

        @ApiModelProperty("用户昵称")
        private Long groupUserId;

        @ApiModelProperty("分组图标")
        private String groupIcon;

        @ApiModelProperty("分组名称")
        private String groupName;

        @ApiModelProperty("分组数量")
        private Integer groupCount;
    }

}
