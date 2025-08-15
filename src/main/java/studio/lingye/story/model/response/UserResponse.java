package studio.lingye.story.model.response;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class UserResponse {

    @Data
    public static class DetailResponse{
        /**
         * 用户ID
         */
        private Long userId;

        /**
         * 用户手机号
         */
        private String userMobile;

        /**
         * 用户昵称
         */
        private String userName;

        /**
         * 用户性别 0-报名 1-男 2-女
         */
        private Integer userSex;

        /**
         * 用户头像
         */
        private String userAvatar;
    }

    @Data
    @ApiModel("未读消息")
    public static class UnreadMsgResponse{

        @ApiModelProperty("未读消息数")
        private Integer unreadMsgCount;

        @ApiModelProperty("未读事件消息数")
        private Integer unreadSmCount;

        @ApiModelProperty("最新一条消息")
        private MessageResponse.DetailResponse lastMsg;

        @ApiModelProperty("最新一条事件消息")
        private StoryMessageResponse.DetailResponse lastSm;

    }

    @Data
    @ApiModel("看板")
    public static class DashboardResponse {

        @ApiModelProperty("事件数量")
        private Integer storyCount;

        @ApiModelProperty("最近的事件日期")
        private Date endStoryDate;

        @ApiModelProperty("最开始的事件日期")
        private Date startStoryDate;

        @ApiModelProperty("月视图")
        private List<DashboardMonthItem> monthView;

        @ApiModelProperty("该用户的分类统计信息")
        private List<DashboardCategoryItem> categoryList;

        @ApiModelProperty("该用户的标签统计信息")
        private List<DashboardLabelItem> labelList;

        @ApiModelProperty("朋友列表")
        private List<StoryFriendResponse.FriendResponse> friendList;

    }

    @Data
    @ApiModel("看板-月视图")
    public static class DashboardMonthItem {

        @ApiModelProperty("月")
        private String monthStr;

        @ApiModelProperty("当月下的分类统计信息")
        private List<DashboardCategoryItem> categoryList;

    }

    @Data
    @ApiModel("看板-分类统计")
    public static class DashboardCategoryItem {

        @ApiModelProperty("分类ID")
        private Long categoryId;

        @ApiModelProperty("分类名称")
        private String categoryName;

        @ApiModelProperty("分类下的数量")
        private Integer count;

    }

    @Data
    @ApiModel("看板-标签统计")
    public static class DashboardLabelItem {

        @ApiModelProperty("分类ID")
        private Long labelId;

        @ApiModelProperty("分类名称")
        private String labelName;

        @ApiModelProperty("分类下的数量")
        private Integer count;

    }

}
