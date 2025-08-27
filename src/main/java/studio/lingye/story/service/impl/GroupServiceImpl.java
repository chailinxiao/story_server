package studio.lingye.story.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import studio.lingye.story.converter.GroupConverter;
import studio.lingye.story.mapper.GroupMapper;
import studio.lingye.story.model.po.Group;
import studio.lingye.story.model.request.GroupRequest;
import studio.lingye.story.model.response.GroupResponse;
import studio.lingye.story.service.IGroupService;
import studio.lingye.story.util.ResponseResult;

@Service
public class GroupServiceImpl extends ServiceImpl<GroupMapper, Group> implements IGroupService {

    @Autowired
    private GroupConverter groupConverter;

    @Override
    public ResponseResult<IPage<GroupResponse.DetailResponse>> pageList(GroupRequest.QueryRequest request) {
        QueryWrapper<Group> queryWrapper = buildQueryWrapper(request);
        queryWrapper.lambda().orderByAsc(Group::getGroupId);
        IPage<Group> page = this.page(new Page<>(request.getPageNum(), request.getPageSize()),queryWrapper);
        IPage<GroupResponse.DetailResponse> convert = page.convert(e -> {
            return groupConverter.entity2DetailResponse(e);
        });
        return ResponseResult.success(convert);
    }

    @Transactional
    @Override
    public ResponseResult<Void> saveGroup(GroupRequest.SaveRequest saveRequest) {
        Group group = this.getById(saveRequest.getGroupId());
        if (group == null) {
            group = new Group();
        }
        group.setGroupIcon(saveRequest.getGroupIcon());
        group.setGroupName(saveRequest.getGroupName());
        group.setGroupUserId(saveRequest.getUserId());
        this.saveOrUpdate(group);
        return ResponseResult.success();
    }

    @Override
    public ResponseResult<Void> removeGroup(GroupRequest.QueryRequest queryRequest) {
        this.removeById(queryRequest.getGroupId());
        return ResponseResult.success();
    }

    private QueryWrapper<Group> buildQueryWrapper(GroupRequest.QueryRequest request) {
        QueryWrapper<Group> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Group::getGroupUserId, request.getUserId());
        return queryWrapper;
    }

}
