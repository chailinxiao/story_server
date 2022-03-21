package studio.lingye.story.config;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import studio.lingye.story.client.sms.UniSmsClient;
import studio.lingye.story.constant.SystemConstant;

@Configuration
public class SmsConfig {

    @Value("${sms.uni.accessId}")
    private String accessId;

    @Value("${sms.uni.accessSecret}")
    private String accessSecret;

    @Value("${sms.uni.signature}")
    private String signature;

    @Bean
    public UniSmsClient uniSmsClient() {
        UniSmsClient uniSmsClient = new UniSmsClient(accessId, accessSecret);
        if (StringUtils.isNotBlank(signature)) {
            uniSmsClient.setSignature(signature);
        } else {
            uniSmsClient.setSignature(SystemConstant.SMS_SIGNATURE);
        }
        return uniSmsClient;
    }

}
