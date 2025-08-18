package studio.lingye.story.config;

import cn.jiguang.sdk.api.PushApi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PushConfig {


    @Value("${push.jiguang.appKey}")
    private String appKey;

    @Value("${push.jiguang.masterSecret}")
    private String masterSecret;

    @Bean
    public PushApi pushClient() {
        return new PushApi.Builder()
                .setAppKey(appKey)
                .setMasterSecret(masterSecret)
                .build();
    }

}
