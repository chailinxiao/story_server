package studio.lingye.story.converter;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import studio.lingye.story.model.po.Label;
import studio.lingye.story.model.response.LabelResponse;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface LabelConverter {

    LabelResponse.DetailResponse entity2DetailResponse(Label label);

}
