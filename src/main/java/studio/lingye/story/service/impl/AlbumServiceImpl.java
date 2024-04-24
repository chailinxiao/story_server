package studio.lingye.story.service.impl;

import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import studio.lingye.story.mapper.AlbumMapper;
import studio.lingye.story.model.bo.ImageBo;
import studio.lingye.story.model.po.Album;
import studio.lingye.story.model.po.Story;
import studio.lingye.story.service.IAlbumService;

import java.util.List;

@Service
public class AlbumServiceImpl extends ServiceImpl<AlbumMapper, Album> implements IAlbumService {

    @Override
    public boolean publish(Album album, Story story) {
        album.setAlbumImg(processImageBo(album.getAlbumImg()));
        boolean b = this.saveOrUpdate(album);
        return b;
    }

    @Override
    public boolean update(Album album) {
        album.setAlbumImg(processImageBo(album.getAlbumImg()));
        return this.updateById(album);
    }

    private String processImageBo(String imgStr) {
        if (StringUtils.isBlank(imgStr)) {
            return null;
        }
        List<ImageBo> imageBoList = JSON.parseArray(imgStr, ImageBo.class);
        imageBoList.forEach(e -> {
            if (StringUtils.isBlank(e.getThumbnail())) {
                e.setThumbnail(e.getUrl() + "?/0/w/200/h/200");
            }
        });
        return JSON.toJSONString(imageBoList);
    }

}
