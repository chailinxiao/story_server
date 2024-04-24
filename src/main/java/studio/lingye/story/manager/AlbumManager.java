package studio.lingye.story.manager;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import studio.lingye.story.converter.AlbumConverter;
import studio.lingye.story.model.po.Album;
import studio.lingye.story.model.response.AlbumResponse;

import java.util.*;

@Service
public class AlbumManager {

    @Autowired
    private AlbumConverter albumConverter;


    public List<AlbumResponse> toAlbumResponseList(List<Album> list, Long userId) {
        if (CollectionUtils.isEmpty(list)) {
            return Collections.emptyList();
        }
        List<AlbumResponse> retList = new ArrayList<>();
        list.forEach(e -> {
            AlbumResponse albumResponse = albumConverter.album2Response(e);
            retList.add(albumResponse);
        });
        return retList;
    }

    public AlbumResponse toAlbumResponse(Album album, Long userId) {
        return albumConverter.album2Response(album);
    }

}
