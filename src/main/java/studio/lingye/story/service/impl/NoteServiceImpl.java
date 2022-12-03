package studio.lingye.story.service.impl;

import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import studio.lingye.story.constant.enums.LikeTypeEnum;
import studio.lingye.story.model.bo.ImageBo;
import studio.lingye.story.model.po.Like;
import studio.lingye.story.model.po.Note;
import studio.lingye.story.mapper.NoteMapper;
import studio.lingye.story.model.po.Story;
import studio.lingye.story.model.po.StoryPhoto;
import studio.lingye.story.service.ILikeService;
import studio.lingye.story.service.INoteService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import studio.lingye.story.service.IStoryPhotoService;
import studio.lingye.story.service.IStoryService;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 笔记信息表 服务实现类
 * </p>
 *
 * @author chailinxiao
 * @since 2022-02-16
 */
@Service
public class NoteServiceImpl extends ServiceImpl<NoteMapper, Note> implements INoteService {

    @Autowired
    private ILikeService likeService;

    @Autowired
    private IStoryPhotoService storyPhotoService;

    @Override
    public boolean publish(Note note, Story story) {
        boolean b = this.saveOrUpdate(note);
        if (b && story != null && StringUtils.isNotBlank(note.getNoteImg())) {
            List<ImageBo> imageBoList = JSON.parseArray(note.getNoteImg(), ImageBo.class);
            List<StoryPhoto> photoList = new ArrayList<>();
            imageBoList.forEach(e -> {
                StoryPhoto storyPhoto = new StoryPhoto();
                storyPhoto.setSpStoryId(story.getStoryId());
                storyPhoto.setSpUserId(note.getNoteUserId());
                storyPhoto.setSpCreateTime(note.getNoteCreateTime());
                storyPhoto.setSpUpdateTime(note.getNoteUpdateTime());
                storyPhoto.setSpUrl(e.getUrl());
                storyPhoto.setSpWidth(e.getWidth());
                storyPhoto.setSpHeight(e.getHeight());
                photoList.add(storyPhoto);
            });
            if (!photoList.isEmpty()) {
                storyPhotoService.saveBatch(photoList);
            }
        }
        return b;
    }

    @Override
    public boolean like(Long noteId, Long userId) {
        Like like = new Like();
        like.setLikeCreateTime(LocalDateTime.now());
        like.setLikeUpdateTime(LocalDateTime.now());
        like.setLikeUserId(userId);
        like.setLikeType(LikeTypeEnum.NOTE.getCode());
        like.setLikeTargetId(noteId);
        boolean save = likeService.save(like);
        if (save) {
            this.lambdaUpdate()
                    .setSql("note_like_count=note_like_count+1")
                    .eq(Note::getNoteId, noteId)
                    .update();
        }
        return save;
    }

    @Override
    public boolean unlike(Long noteId, Long userId) {
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("like_user_id", userId);
        queryWrapper.eq("like_type", LikeTypeEnum.NOTE.getCode());
        queryWrapper.eq("like_target_id", noteId);
        boolean remove = likeService.remove(queryWrapper);
        if (remove) {
            this.lambdaUpdate()
                    .setSql("note_like_count=note_like_count-1")
                    .eq(Note::getNoteId, noteId)
                    .update();
        }
        return remove;
    }

}
