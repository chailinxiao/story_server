package studio.lingye.story.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import studio.lingye.story.converter.CategoryConverter;
import studio.lingye.story.mapper.CategoryMapper;
import studio.lingye.story.model.po.Category;
import studio.lingye.story.model.request.CategoryRequest;
import studio.lingye.story.model.response.CategoryResponse;
import studio.lingye.story.service.ICategoryService;
import studio.lingye.story.util.ResponseResult;

@Service
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category> implements ICategoryService {

    @Autowired
    private CategoryConverter categoryConverter;

    @Override
    public ResponseResult<IPage<CategoryResponse.DetailResponse>> pageList(CategoryRequest.QueryRequest request) {
        QueryWrapper<Category> queryWrapper = buildQueryWrapper(request);
        queryWrapper.lambda().orderByAsc(Category::getCategoryId);
        IPage<Category> page = this.page(new Page<>(request.getPageNum(), request.getPageSize()),queryWrapper);
        IPage<CategoryResponse.DetailResponse> convert = page.convert(e -> {
            return categoryConverter.entity2DetailResponse(e);
        });
        return ResponseResult.success(convert);
    }

    @Transactional
    @Override
    public ResponseResult<Void> saveCategory(CategoryRequest.SaveRequest saveRequest) {
        Category category = this.getById(saveRequest.getCategoryId());
        if (category == null) {
            category = new Category();
        }
        category.setCategoryName(saveRequest.getCategoryName());
        category.setCategoryUserId(saveRequest.getUserId());
        category.setCategoryCount(0);
        this.saveOrUpdate(category);
        return ResponseResult.success();
    }

    @Override
    public ResponseResult<Void> removeCategory(CategoryRequest.QueryRequest queryRequest) {
        this.removeById(queryRequest.getCategoryId());
        return ResponseResult.success();
    }

    private QueryWrapper<Category> buildQueryWrapper(CategoryRequest.QueryRequest request) {
        QueryWrapper<Category> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Category::getCategoryUserId, request.getUserId());
        return queryWrapper;
    }

}
