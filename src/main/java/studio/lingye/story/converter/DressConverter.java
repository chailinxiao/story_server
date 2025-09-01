package studio.lingye.story.converter;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import studio.lingye.story.model.po.Dress;
import studio.lingye.story.model.response.DressResponse;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface DressConverter {

    DressResponse.DetailResponse entity2DetailResponse(Dress dress);
    List<DressResponse.DetailResponse> entity2DetailResponseList(List<Dress> list);

}
