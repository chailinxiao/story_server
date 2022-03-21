package studio.lingye.story.manager;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import studio.lingye.story.constant.cache.TokenCacheConstant;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class TokenManager {

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    public String generate(Long userId) {
        String token = UUID.randomUUID().toString();
        String tokenKey = TokenCacheConstant.getTokenKey(token);
        stringRedisTemplate.opsForValue().set(tokenKey, String.valueOf(userId), TokenCacheConstant.TOKEN_EXPIRED, TimeUnit.SECONDS);
        return token;
    }

    public boolean checkToken(String token, String userId) {
        String tokenKey = TokenCacheConstant.getTokenKey(token);
        String tokenRemote = stringRedisTemplate.opsForValue().get(tokenKey);
        if (StringUtils.isNotBlank(tokenRemote) && tokenRemote.equals(userId)) {
            return true;
        }
        return false;
    }

}
