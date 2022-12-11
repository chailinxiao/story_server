package studio.lingye.story.manager;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import studio.lingye.story.client.sms.UniSmsClient;
import studio.lingye.story.constant.cache.SmsCacheConstant;
import studio.lingye.story.exception.CodeMessageException;
import studio.lingye.story.util.MessageCode;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Service
public class SmsManager {

    private static final Logger logger = LoggerFactory.getLogger(SmsManager.class);

    @Autowired
    private UniSmsClient uniSmsClient;

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    /**
     * 发送验证码类短信
     * @param templateId
     * @param mobile
     */
    public void sendVerifySms(String templateId, String mobile) {
        this.checkFrequency(templateId, mobile);
        String code = RandomStringUtils.randomNumeric(6);
        logger.info("sendVerifySms templateId: {}, mobile: {}, code: {}", templateId, mobile, code);
        // 发送短信
        Map<String, String> templateData = new HashMap<>();
        templateData.put("code", code);
        uniSmsClient.templateSend(mobile, templateId, templateData);
        // 记录key
        String codeKey = SmsCacheConstant.getCodeKey(templateId, code);
        stringRedisTemplate.opsForValue().set(codeKey, mobile, SmsCacheConstant.CODE_EXPIRED, TimeUnit.SECONDS);
    }

    /**
     * 检查验证码是否正确
     * @param templateId
     * @param mobile
     * @param code
     * @return
     */
    public boolean checkVerifySms(String templateId, String mobile, String code) {
        String codeKey = SmsCacheConstant.getCodeKey(templateId, code);
        String s = stringRedisTemplate.opsForValue().get(codeKey);
        if (StringUtils.isNotBlank(s) && s.equals(mobile)) {
            return true;
        }
        return false;
    }

    private void checkFrequency(String templateId, String mobile) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        String format = sdf.format(new Date());
        String codeFrequencyKey = SmsCacheConstant.getCodeFrequencyKey(templateId, mobile, format);
        Long increment = stringRedisTemplate.opsForValue().increment(codeFrequencyKey);
        if (increment >= SmsCacheConstant.CODE_FREQUENCY_LIMIT) {
            throw new CodeMessageException(MessageCode.THIRD_SMS_FREQUENCY);
        }
    }

}
