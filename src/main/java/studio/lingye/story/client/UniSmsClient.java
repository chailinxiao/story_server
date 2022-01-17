package studio.lingye.story.client;

import com.apistd.uni.Uni;
import com.apistd.uni.UniException;
import com.apistd.uni.UniResponse;
import com.apistd.uni.sms.UniMessage;
import com.apistd.uni.sms.UniSMS;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;

public class UniSmsClient {

    private static final Logger logger = LoggerFactory.getLogger(UniSmsClient.class);

    private String accessKeyId;

    private String accessKeySecret;

    UniSmsClient(String accessKeyId, String accessKeySecret) {
        this.accessKeyId = accessKeyId;
        this.accessKeySecret = accessKeySecret;
        Uni.init(this.accessKeyId, this.accessKeySecret);
    }

    public void send(String mobile) {
        // 设置自定义参数 (变量短信)
        Map<String, String> templateData = new HashMap<String, String>();
        templateData.put("code", "6666");

        // 构建信息
        UniMessage message = UniSMS.buildMessage()
                .setTo(mobile)
                .setSignature("UniSMS")
                .setTemplateId("pub_verif_login")
                .setTemplateData(templateData);

        // 发送短信
        try {
            UniResponse res = message.send();
            logger.info("send response : {}", res);
        } catch (UniException e) {
            logger.error("send error", e);
        }


    }

}
