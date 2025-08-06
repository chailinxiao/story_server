package studio.lingye.story.converter;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import studio.lingye.story.model.po.User;
import studio.lingye.story.model.response.UserResponse;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserConverter {

    UserResponse.DetailResponse entity2DetailResponse(User user);


    UserResponse userPo2Response(User user);

    List<UserResponse> userPoList2Response(List<User> userList);

}
