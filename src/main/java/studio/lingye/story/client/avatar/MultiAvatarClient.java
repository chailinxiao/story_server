package studio.lingye.story.client.avatar;

import com.apistd.uni.Uni;

public class MultiAvatarClient {

    private static final String AVATAR_PREFIX = "https://api.multiavatar.com/";

    private String apiKey;

    public MultiAvatarClient(String apiKey) {
        this.apiKey = apiKey;
    }

    public String generateAvatar(String key, String ext) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(AVATAR_PREFIX);
        stringBuilder.append(key);
        stringBuilder.append(".").append(ext);
        stringBuilder.append("?apiKey=").append(apiKey);
        return stringBuilder.toString();
    }

    public String getApiKey() {
        return apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }
}
