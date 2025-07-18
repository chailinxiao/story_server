package studio.lingye.story.converter;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import studio.lingye.story.model.po.Friend;
import studio.lingye.story.model.response.FriendResponse;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface FriendConverter {

    FriendResponse.DetailResponse entity2DetailResponse(Friend friend);

    Friend copy(Friend friend);

}
