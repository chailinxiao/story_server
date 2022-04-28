package studio.lingye.story.client.oss;

import lombok.Data;

@Data
public class BaseResponse {

    public String key;

    public String hash;

    public String bucket;

    public long fsize;

}
