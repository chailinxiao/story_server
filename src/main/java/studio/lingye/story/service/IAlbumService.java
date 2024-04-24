package studio.lingye.story.service;

import com.baomidou.mybatisplus.extension.service.IService;
import studio.lingye.story.model.po.Album;
import studio.lingye.story.model.po.Note;
import studio.lingye.story.model.po.Story;

public interface IAlbumService extends IService<Album> {

    boolean publish(Album album, Story story);

    boolean update(Album album);

}
