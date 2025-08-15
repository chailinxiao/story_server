package studio.lingye.story.converter;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import studio.lingye.story.model.po.Message;
import studio.lingye.story.model.response.MessageResponse;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface MessageConverter {

    MessageResponse.DetailResponse entity2DetailResponse(Message message);
    List<MessageResponse.DetailResponse> entity2DetailResponseList(List<Message> list);

}
