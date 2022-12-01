package studio.lingye.story.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import studio.lingye.story.client.avatar.MultiAvatarClient;

@Configuration
public class AvatarConfig {

    @Bean
    public MultiAvatarClient multiAvatarClient() {
        return new MultiAvatarClient("oBNH3lEcJ7T4sR");
    }

}
