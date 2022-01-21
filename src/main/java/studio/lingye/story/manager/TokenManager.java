package studio.lingye.story.manager;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class TokenManager {

    @Autowired
    private StringRedisTemplate stringRedisTemplate;



}
