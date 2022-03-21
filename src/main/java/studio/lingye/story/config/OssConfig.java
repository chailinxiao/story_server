package studio.lingye.story.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import studio.lingye.story.client.oss.QiNiuOssClient;

@Configuration
public class OssConfig {

    @Value("${oss.qiniu.accessKey}")
    private String accessKey;

    @Value("${oss.qiniu.secretKey}")
    private String secretKey;

    @Value("${oss.qiniu.bucket}")
    private String bucket;

    @Bean
    public QiNiuOssClient qiNiuOssClient() {
        QiNiuOssClient qiNiuOssClient = new QiNiuOssClient(accessKey, secretKey, bucket);
        return qiNiuOssClient;
    }

}
