package studio.lingye.story.model.request;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.request.base.BasePageRequest;
import studio.lingye.story.model.request.base.BaseRequest;

import java.util.Date;
import java.util.List;

public class StoryUserRequest {

    @Data
    @EqualsAndHashCode(callSuper = true)
    @ApiModel("")
    public static class QueryRequest extends BasePageRequest {

        @ApiModelProperty("ID")
        private Long storyId;

        @ApiModelProperty("ID")
        private Long targetUserId;

        @ApiModelProperty("ID")
        private List<Integer> roleTypes;

        @ApiModelProperty("ID")
        private Integer engagementStart;

        @ApiModelProperty("ID")
        private Integer engagementEnd;

        @ApiModelProperty("分组ID")
        private Long groupId;

    }

    @Data
    @EqualsAndHashCode(callSuper = true)
    @ApiModel("保存事件")
    public static class SaveRequest extends BaseRequest {

        @ApiModelProperty("事件ID")
        private Long storyId;

        @ApiModelProperty("事件封面")
        private String storyCover;

        @ApiModelProperty("故事名称")
        private String storyName;

        @ApiModelProperty("故事描述")
        private String storyDesc;

        @ApiModelProperty("故事标签名称")
        private String storyLocation;

        @ApiModelProperty("故事标签名称")
        private Integer storyType;

        @ApiModelProperty("故事开始事件")
        private String storyBeginTimeStr;

        @ApiModelProperty("贴纸")
        private Long dressId;

        @ApiModelProperty("所属分组")
        private String groupIds;
    }



    @Data
    @EqualsAndHashCode(callSuper = true)
    public static class JoinRequest extends BaseRequest {

        private Long storyId;

        private String storyCode;

        /**
         * 用户角色
         */
        private Integer suRole;

        /**
         * 用户参与度
         */
        private Integer suEngagement;

    }

    @Data
    @EqualsAndHashCode(callSuper = true)
    public static class QuitRequest extends BaseRequest {

        private Long storyId;

    }

}
