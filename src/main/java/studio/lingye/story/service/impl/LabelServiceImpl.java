package studio.lingye.story.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import studio.lingye.story.converter.LabelConverter;
import studio.lingye.story.mapper.LabelMapper;
import studio.lingye.story.model.po.Label;
import studio.lingye.story.model.request.LabelPageMoreRequest;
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
    public ResponseResult<IPage<LabelResponse>> pageMore(LabelPageMoreRequest request) {
        QueryWrapper<Label> labelQueryWrapper = new QueryWrapper<>();
        labelQueryWrapper.lambda().orderByAsc(Label::getLabelId);
        IPage<Label> page = this.page(new Page<>(request.getPageNum(), request.getPageSize()),labelQueryWrapper);
        IPage<LabelResponse> convert = page.convert(e -> {
            return labelConverter.entity2Response(e);
        });
        return ResponseResult.success(convert);
    }

}
