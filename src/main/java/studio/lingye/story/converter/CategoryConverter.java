package studio.lingye.story.converter;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import studio.lingye.story.model.po.Category;
import studio.lingye.story.model.request.CategoryRequest;
import studio.lingye.story.model.response.CategoryResponse;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CategoryConverter {

    CategoryResponse.DetailResponse entity2DetailResponse(Category category);

    Category saveRequest2Entity(CategoryRequest.SaveRequest saveRequest);
}
