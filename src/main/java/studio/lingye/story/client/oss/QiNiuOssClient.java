package studio.lingye.story.client.oss;

import com.qiniu.common.QiniuException;
import com.qiniu.http.Response;
import com.qiniu.storage.Configuration;
import com.qiniu.storage.Region;
import com.qiniu.storage.UploadManager;
import com.qiniu.storage.model.DefaultPutRet;
import com.qiniu.util.Auth;
import com.qiniu.util.StringMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import studio.lingye.story.exception.CodeMessageException;
import studio.lingye.story.util.MessageCode;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.*;

public class QiNiuOssClient {

    private static final Logger logger = LoggerFactory.getLogger(QiNiuOssClient.class);

    private String accessKey;

    private String secretKey;

    private String bucket;

    public QiNiuOssClient(String accessKey, String secretKey, String bucket) {
        this.accessKey = accessKey;
        this.secretKey = secretKey;
        this.bucket = bucket;
    }

    public String uploadToken() {
        Auth auth = Auth.create(accessKey, secretKey);
        String upToken = auth.uploadToken(bucket);
        return upToken;
    }

    public ImageResponse uploadImage(String key, File file) {
        BufferedImage image = null;
        try {
            image = ImageIO.read(file);
        } catch (IOException e) {
            throw new CodeMessageException(MessageCode.SERVICE_ERROR);
        }

        //构造一个带指定 Region 对象的配置类
        Configuration cfg = new Configuration(regionCnEast2());
        //...其他参数参考类注释
        UploadManager uploadManager = new UploadManager(cfg);

        StringMap policy = new StringMap();
        //自定义上传后返回内容，返回自定义参数，需要设置 x:参数名称，注意下面
        policy.put("returnBody", "{\"key\":\"$(key)\",\"hash\":\"$(etag)\",\"fsize\",$(fsize)}");

        Auth auth = Auth.create(accessKey, secretKey);
        String upToken = auth.uploadToken(bucket);
        try {
            Response response = uploadManager.put(file, key, upToken);
            ImageResponse imageResponse = response.jsonToObject(ImageResponse.class);
            imageResponse.setWidth(image.getWidth());
            imageResponse.setHeight(image.getHeight());
            return imageResponse;
        } catch (QiniuException ex) {
            throw new CodeMessageException(MessageCode.SERVICE_ERROR);
        }
    }

    public String getBucket() {
        return bucket;
    }

    public void setBucket(String bucket) {
        this.bucket = bucket;
    }

    private Region regionCnEast2() {
        return (new Region.Builder()).region("cn-east-2")
                .srcUpHost("up-cn-east-2.qiniup.com")
                .accUpHost("upload-cn-east-2.qiniup.com")
                .iovipHost("iovip-cn-east-2.qiniuio.com")
                .rsHost("rs-cn-east-2.qiniuapi.com")
                .rsfHost("rsf-cn-east-2.qiniuapi.com")
                .apiHost("api.qiniu.com")
                .build();
    }
}
