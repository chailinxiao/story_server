package studio.lingye.story.converter;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import studio.lingye.story.model.po.Label;
import studio.lingye.story.model.response.LabelResponse;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface LabelConverter {

    List<LabelResponse> entity2ResponseList(List<Label> list);

    LabelResponse entity2Response(Label label);

}
