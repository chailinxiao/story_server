package studio.lingye.story.converter;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import studio.lingye.story.model.po.Group;
import studio.lingye.story.model.request.GroupRequest;
import studio.lingye.story.model.response.GroupResponse;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface GroupConverter {

    GroupResponse.DetailResponse entity2DetailResponse(Group group);

    Group saveRequest2Entity(GroupRequest.SaveRequest saveRequest);
}
