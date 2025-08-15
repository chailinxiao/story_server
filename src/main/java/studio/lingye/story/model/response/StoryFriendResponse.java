package studio.lingye.story.model.response;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

public class StoryFriendResponse {

    @Data
    @ApiModel("朋友")
    public static class FriendResponse {

        @ApiModelProperty("我的ID")
        private Long sfMineId;

        @ApiModelProperty("朋友ID")
        private Long sfFriendId;

        @ApiModelProperty("总亲密度")
        private Integer sfEngagement;

        @ApiModelProperty("共同事件数量")
        private Integer storyCount;

        @ApiModelProperty("朋友昵称")
        private String friendName;

        @ApiModelProperty("用户性别 0-报名 1-男 2-女")
        private Integer friendSex;

        @ApiModelProperty("用户头像")
        private String friendAvatar;

        @ApiModelProperty("用户简介")
        private String friendBrief;
    }

}
