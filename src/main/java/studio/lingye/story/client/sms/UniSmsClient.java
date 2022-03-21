package studio.lingye.story.client.sms;

import com.apistd.uni.Uni;
import com.apistd.uni.UniException;
import com.apistd.uni.UniResponse;
import com.apistd.uni.sms.UniMessage;
import com.apistd.uni.sms.UniSMS;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import studio.lingye.story.exception.CodeMessageException;
import studio.lingye.story.util.MessageCode;

import java.util.Map;

public class UniSmsClient {

    private static final Logger logger = LoggerFactory.getLogger(UniSmsClient.class);

    private String accessKeyId;

    private String accessKeySecret;

    private String signature;

    public UniSmsClient(String accessKeyId, String accessKeySecret) {
        this.accessKeyId = accessKeyId;
        this.accessKeySecret = accessKeySecret;
        Uni.init(this.accessKeyId, this.accessKeySecret);
    }

    public UniResponse templateSend(String mobile, String templateId, Map<String, String> templateData) {
        // 构建信息
        UniMessage message = UniSMS.buildMessage()
                .setTo(mobile)
                .setSignature(signature)
                .setTemplateId(templateId)
                .setTemplateData(templateData);
        // 发送短信
        try {
            UniResponse res = message.send();
            logger.info("send response : {}", res);
            return res;
        } catch (UniException e) {
            logger.error("send error", e);
            throw new CodeMessageException(MessageCode.THIRD_SMS_ERROR);
        }
    }

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }
}
