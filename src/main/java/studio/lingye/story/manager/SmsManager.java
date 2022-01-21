package studio.lingye.story.manager;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.RandomUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import studio.lingye.story.client.UniSmsClient;
import studio.lingye.story.constant.cache.SmsCacheConstant;

import java.util.HashMap;
import java.util.Map;

@Service
public class SmsManager {

    @Autowired
    private UniSmsClient uniSmsClient;

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    public void sendVerifySms(String templateId, String mobile) {
        String code = RandomStringUtils.randomNumeric(6);
        Map<String, String> templateData = new HashMap<>();
        templateData.put("code", code);
        uniSmsClient.templateSend(mobile, templateId, templateData);

        String codeKey = SmsCacheConstant.getCodeKey(templateId, code);
        stringRedisTemplate.opsForValue().set(codeKey, mobile);
    }



}
