package studio.lingye.story.model.response;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

public class MessageResponse {

    @Data
    @ApiModel("系统消息")
    public static class DetailResponse {

        @ApiModelProperty("消息ID")
        private Long messageId;

        @ApiModelProperty("消息接收者ID")
        private Long messageUserId;

        @ApiModelProperty("消息标题")
        private String messageTitle;

        @ApiModelProperty("消息内容")
        private String messageContent;

        @ApiModelProperty("消息链接")
        private String messageLink;

        @ApiModelProperty("消息状态")
        private Integer messageStatus;

        @ApiModelProperty("创建事件")
        private Date createTime;

    }

}
