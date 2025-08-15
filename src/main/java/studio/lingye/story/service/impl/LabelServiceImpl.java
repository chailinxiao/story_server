package studio.lingye.story.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import studio.lingye.story.converter.LabelConverter;
import studio.lingye.story.mapper.LabelMapper;
import studio.lingye.story.model.po.Label;
import studio.lingye.story.model.request.LabelRequest;
import studio.lingye.story.model.response.LabelResponse;
import studio.lingye.story.service.ILabelService;
import studio.lingye.story.util.ResponseResult;

/**
 * <p>
 * 用户信息表 服务实现类
 * </p>
 *
 * @author chailinxiao
 * @since 2022-01-17
 */
@Service
public class LabelServiceImpl extends ServiceImpl<LabelMapper, Label> implements ILabelService {

    @Autowired
    private LabelConverter labelConverter;

    @Override
    public ResponseResult<IPage<LabelResponse.DetailResponse>> pageList(LabelRequest.QueryRequest request) {
        QueryWrapper<Label> queryWrapper = buildQueryWrapper(request);
        queryWrapper.lambda().orderByAsc(Label::getLabelId);
        IPage<Label> page = this.page(new Page<>(request.getPageNum(), request.getPageSize()),queryWrapper);
        IPage<LabelResponse.DetailResponse> convert = page.convert(e -> {
            return labelConverter.entity2DetailResponse(e);
        });
        return ResponseResult.success(convert);
    }

    @Transactional
    @Override
    public ResponseResult<Void> saveLabel(LabelRequest.SaveRequest saveRequest) {
        Label label = this.getById(saveRequest.getLabelId());
        if (label == null) {
            label = new Label();
        }
        label.setLabelName(saveRequest.getLabelName());
        label.setLabelUserId(saveRequest.getUserId());
        label.setLabelCount(0);
        this.saveOrUpdate(label);
        return ResponseResult.success();
    }

    @Override
    public ResponseResult<Void> removeLabel(LabelRequest.QueryRequest queryRequest) {
        this.removeById(queryRequest.getLabelId());
        return ResponseResult.success();
    }

    private QueryWrapper<Label> buildQueryWrapper(LabelRequest.QueryRequest request) {
        QueryWrapper<Label> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Label::getLabelUserId, request.getUserId());
        return queryWrapper;
    }
}
