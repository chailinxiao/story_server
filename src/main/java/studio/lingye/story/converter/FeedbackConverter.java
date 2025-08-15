package studio.lingye.story.converter;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.ReportingPolicy;
import studio.lingye.story.model.po.Feedback;
import studio.lingye.story.model.request.FeedbackRequest;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface FeedbackConverter {

    @Mappings({
            @Mapping(target = "fbUserId", source = "userId"),
            @Mapping(target = "fbType", source = "type"),
            @Mapping(target = "fbContent", source = "content"),
    })
    Feedback saveRequest2Entity(FeedbackRequest.SaveRequest request);
}
