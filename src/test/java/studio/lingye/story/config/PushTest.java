package studio.lingye.story.config;

import cn.jiguang.sdk.api.PushApi;
import cn.jiguang.sdk.bean.push.PushSendParam;
import cn.jiguang.sdk.bean.push.audience.Audience;
import cn.jiguang.sdk.bean.push.message.custom.CustomMessage;
import cn.jiguang.sdk.enums.platform.Platform;
import studio.lingye.story.constant.enums.StoryMessageStatusEnum;
import studio.lingye.story.constant.enums.StoryMessageTypeEnum;
import studio.lingye.story.model.po.StoryMessage;

import java.util.*;
import java.util.stream.Collectors;

public class PushTest {


    public static void main(String[] args) {
        PushApi pushApi = new PushApi.Builder()
                .setAppKey("437006e5fc2ad121760ae730")
                .setMasterSecret("116c226f0a1ab6acff5e2113")
                .build();

        // 推送
        List<String> aliasList = new ArrayList<>();
        aliasList.add("user_2");

        PushSendParam pushSendParam = new PushSendParam();
        // 通知内容
        Map<String, Object> extrasMap = new HashMap<>();
        extrasMap.put("smType", StoryMessageTypeEnum.JOIN.getCode());
        CustomMessage customMessage = new CustomMessage();
        customMessage.setTitle("申请加入");
        customMessage.setContent("asdasdasd");
        customMessage.setContentType("sm");
        customMessage.setExtras(extrasMap);
        pushSendParam.setCustom(customMessage);
        // 目标人群
        Audience audience = new Audience();
        audience.setAliasList(aliasList);
        // 指定目标
        pushSendParam.setAudience(audience);
        // 指定平台
        pushSendParam.setPlatform(Arrays.asList(Platform.android, Platform.ios));
        pushApi.send(pushSendParam);

    }

}
