package studio.lingye.story.constant.cache;

public class TokenCacheConstant {

    public static String TOKEN_PREFIX = "story:token:";

    public static Integer TOKEN_EXPIRED = 30 * 24 * 60 * 60;

    public static String getTokenKey(String token) {
        return new StringBuffer().append(TOKEN_PREFIX)
                .append(token)
                .toString();
    }

}
