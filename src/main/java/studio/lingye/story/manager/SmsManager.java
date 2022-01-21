package studio.lingye.story.manager;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import studio.lingye.story.client.UniSmsClient;

import java.util.HashMap;
import java.util.Map;

@Service
public class SmsManager {

    @Autowired
    private UniSmsClient uniSmsClient;

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    public void sendVerifySms(String templateId, String mobile) {
        String code = "1234";

        Map<String, String> templateData = new HashMap<>();
        templateData.put("code", code);
        uniSmsClient.templateSend(mobile, templateId, templateData);

    }

}
