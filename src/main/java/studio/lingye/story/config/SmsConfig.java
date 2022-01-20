package studio.lingye.story.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import studio.lingye.story.client.UniSmsClient;

@Configuration
public class SmsConfig {

    @Value("${sms.uni.accessId}")
    private String accessId;

    @Value("${sms.uni.accessSecret}")
    private String accessSecret;

    @Bean
    public UniSmsClient uniSmsClient() {
        return new UniSmsClient(accessId, accessSecret);
    }

}
