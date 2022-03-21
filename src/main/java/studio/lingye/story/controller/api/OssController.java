package studio.lingye.story.controller.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import studio.lingye.story.annotation.SkipToken;
import studio.lingye.story.client.oss.QiNiuOssClient;
import studio.lingye.story.model.response.QiNiuTmpSecret;
import studio.lingye.story.util.ResponseResult;

@RestController
@RequestMapping("api/oss")
public class OssController {

    @Autowired
    private QiNiuOssClient qiNiuOssClient;

    @PostMapping("/qiniu/tmpSecret")
    @SkipToken
    public ResponseResult<QiNiuTmpSecret> qnTmpSecret() {
        String uploadToken = qiNiuOssClient.uploadToken();
        QiNiuTmpSecret qiNiuTmpSecret = new QiNiuTmpSecret();
        qiNiuTmpSecret.setBucket(qiNiuOssClient.getBucket());
        qiNiuTmpSecret.setUploadToken(uploadToken);
        return ResponseResult.success(qiNiuTmpSecret);
    }

}
