package studio.lingye.story.converter;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import studio.lingye.story.model.po.StorySchedule;
import studio.lingye.story.model.request.StoryScheduleRequest;
import studio.lingye.story.model.response.StoryScheduleResponse;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface StoryScheduleConverter {

    StorySchedule saveRequest2Entity(StoryScheduleRequest.SaveRequest saveRequest);

    StoryScheduleResponse.DetailResponse entity2DetailResponse(StorySchedule storySchedule);
    List<StoryScheduleResponse.DetailResponse> entity2DetailResponseList(List<StorySchedule> list);
}
