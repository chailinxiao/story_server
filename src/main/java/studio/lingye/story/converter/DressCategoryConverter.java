package studio.lingye.story.converter;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import studio.lingye.story.model.po.DressCategory;
import studio.lingye.story.model.response.DressCategoryResponse;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface DressCategoryConverter {

    DressCategoryResponse.DetailResponse entity2DetailResponse(DressCategory dressCategory);
}
