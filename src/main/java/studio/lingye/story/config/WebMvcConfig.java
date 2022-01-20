package studio.lingye.story.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import studio.lingye.story.intercepter.ApiInterceptor;

/**
 * @desc Created by QJC on 2019/11/6.
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        ApiInterceptor apiInterceptor = new ApiInterceptor();
        registry.addInterceptor(apiInterceptor).addPathPatterns("/api/**");
    }

}
