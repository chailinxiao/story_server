package studio.lingye.story.model.response;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

public class LabelResponse {

    @Data
    public static class DetailResponse {

        /**
         * ID
         */
        @TableId(type = IdType.AUTO)
        private Long labelId;

        /**
         * 用户密码
         */
        private String labelName;

        /**
         * 用户昵称
         */
        private String labelCover;

        /**
         * 用户性别 0-报名 1-男 2-女
         */
        private String labelDesc;
    }

}
