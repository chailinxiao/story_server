package studio.lingye.story.controller.api;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import studio.lingye.story.client.oss.ImageResponse;
import studio.lingye.story.client.oss.QiNiuOssClient;
import studio.lingye.story.converter.UserConverter;
import studio.lingye.story.model.po.Story;
import studio.lingye.story.model.po.StoryPhoto;
import studio.lingye.story.model.po.StoryUser;
import studio.lingye.story.model.po.User;
import studio.lingye.story.model.request.*;
import studio.lingye.story.model.response.UserResponse;
import studio.lingye.story.model.response.UserStoryResponse;
import studio.lingye.story.service.IStoryPhotoService;
import studio.lingye.story.service.IStoryService;
import studio.lingye.story.service.IStoryUserService;
import studio.lingye.story.util.MD5Util;
import studio.lingye.story.util.MessageCode;
import studio.lingye.story.util.ResponseResult;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * <p>
 * 故事信息表 前端控制器
 * </p>
 *
 * @author chailinxiao
 * @since 2022-03-20
 */
@RestController
@RequestMapping("/api/story")
public class StoryController {

    private static final Logger logger = LoggerFactory.getLogger(StoryController.class);

    @Autowired
    private IStoryService storyService;

    @Autowired
    private IStoryUserService storyUserService;

    @Autowired
    private IStoryPhotoService storyPhotoService;

    @Autowired
    private UserConverter userConverter;

    @Autowired
    private QiNiuOssClient qiNiuOssClient;

    @PostMapping("pageMore")
    public ResponseResult pageMore(PageMoreStoryRequest request) {
        IPage<StoryUser> page = new Page<>(request.getPageNum(), request.getPageSize());
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("su_user_id", request.getUserId());
        queryWrapper.orderByDesc("su_story_begin_time");
        IPage<StoryUser> pageList = storyUserService.page(page, queryWrapper);

        IPage<UserStoryResponse> convert = pageList.convert(su -> {
            UserStoryResponse response = new UserStoryResponse();
            response.setSuStoryId(su.getSuStoryId());
            response.setSuUserId(su.getSuUserId());
            response.setSuStoryBeginTime(su.getSuStoryBeginTime());
            response.setSuCreateTime(su.getSuCreateTime());
            Story story = storyService.getById(su.getSuStoryId());
            if (story != null) {
                response.setStoryName(story.getStoryName());
                response.setStoryDesc(story.getStoryDesc());
                response.setStoryCover(story.getStoryCover());

                IPage<User> userIPage = storyUserService.pageUserListByStoryId(new Page(1, 3), su.getSuStoryId());
                IPage<UserResponse> userResponseIPage = userIPage.convert(user -> userConverter.userPo2Response(user));
                response.setUserList(userResponseIPage.getRecords());
                response.setStoryUserNumber(userResponseIPage.getTotal());

            }
            return response;
        });
        return ResponseResult.success(convert);
    }

    @PostMapping("create")
    public ResponseResult save(CreateStoryRequest request) {
        Story story = new Story();
        story.setStoryAdminId(request.getUserId());
        story.setStoryName(request.getName());
        story.setStoryDesc(request.getDesc());
        story.setStoryCover(request.getCover());
        story.setStoryType(request.getType());
        if (request.getBeginTime() == null) {
            story.setStoryBeginTime(LocalDateTime.now());
        } else {
//            story.setStoryBeginTime(LocalDateTime.)
        }
        story.setStoryCreateTime(LocalDateTime.now());
        story.setStoryUpdateTime(LocalDateTime.now());
        storyService.create(story);
        return ResponseResult.success();
    }

    @PostMapping("update")
    public ResponseResult update(UpdateStoryRequest request) {
        Story story = storyService.getById(request.getStoryId());
        if (story == null) {
            return ResponseResult.error(MessageCode.SERVICE_USER_NOT_FOUND);
        }
        Story forUpdate = new Story();
        forUpdate.setStoryId(request.getStoryId());
        forUpdate.setStoryUpdateTime(LocalDateTime.now());
        if (StringUtils.isNotBlank(request.getStoryName())) {
            forUpdate.setStoryName(request.getStoryName());
        }
        if (StringUtils.isNotBlank(request.getStoryDesc())) {
            forUpdate.setStoryDesc(request.getStoryDesc());
        }
        if (StringUtils.isNotBlank(request.getStoryCover())) {
            forUpdate.setStoryCover(request.getStoryCover());
        }
        boolean update = storyService.updateById(forUpdate);
        if (!update) {
            return ResponseResult.error(MessageCode.SERVICE_ERROR);
        }
        return ResponseResult.success();
    }

    @PostMapping("listUser")
    public ResponseResult listUser(ListStoryUserRequest request) {
        List<User> list = storyUserService.findUserListByStoryId(request.getStoryId());
        return ResponseResult.success(userConverter.userPoList2Response(list));
    }

    @PostMapping("listPhoto")
    public ResponseResult listPhoto(ListStoryPhotoRequest request) {
        List<StoryPhoto> list = storyPhotoService.lambdaQuery()
                .eq(StoryPhoto::getSpStoryId, request.getStoryId())
                .list();
        return ResponseResult.success(list);
    }

    @PostMapping("join")
    public ResponseResult join(JoinStoryRequest request) {
        storyService.join(request.getUserId(), request.getCode());
        return ResponseResult.success();
    }

    @PostMapping("quit")
    public ResponseResult quit(QuitStoryRequest request) {
        storyService.quit(request.getStoryId(), request.getUserId());
        return ResponseResult.success();
    }

    @PostMapping("addPhoto")
    public ResponseResult addPhoto(AddStoryPhotoRequest request) throws IOException {
        List<StoryPhoto> photoList = new ArrayList<>();
        for (MultipartFile multipartFile : request.getFiles()) {
            String filePath = System.getProperty("java.io.tmpdir");
            File tmpFile = new File(filePath, multipartFile.getOriginalFilename());
            try {
                if (tmpFile.isFile() && tmpFile.exists()) {
                    tmpFile.delete();
                }
                multipartFile.transferTo(tmpFile);
            } catch (IOException exception) {

            }
            String fileMD5 = MD5Util.MD5File(tmpFile);
            String key = "story/" + request.getStoryId() + "/" + fileMD5 + ".jpg";
            ImageResponse imageResponse = qiNiuOssClient.uploadImage(key, tmpFile);

            StoryPhoto storyPhoto = new StoryPhoto();
            photoList.add(storyPhoto);
            storyPhoto.setSpStoryId(request.getStoryId());
            storyPhoto.setSpUserId(request.getUserId());
            storyPhoto.setSpCreateTime(LocalDateTime.now());
            storyPhoto.setSpUpdateTime(LocalDateTime.now());
            storyPhoto.setSpMd5(fileMD5);
            storyPhoto.setSpSize(multipartFile.getSize());
            storyPhoto.setSpWidth(imageResponse.getWidth());
            storyPhoto.setSpHeight(imageResponse.getHeight());
            storyPhoto.setSpUrl("http://qn.story.lingye.site/" + key);
        }
        storyService.addPhoto(request.getUserId(), request.getStoryId(), photoList);
        return ResponseResult.success();
    }

}
