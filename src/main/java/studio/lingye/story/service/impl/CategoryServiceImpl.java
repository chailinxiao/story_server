package studio.lingye.story.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import studio.lingye.story.converter.CategoryConverter;
import studio.lingye.story.converter.DressConverter;
import studio.lingye.story.mapper.CategoryMapper;
import studio.lingye.story.model.po.Category;
import studio.lingye.story.model.po.Dress;
import studio.lingye.story.model.request.CategoryRequest;
import studio.lingye.story.model.response.CategoryResponse;
import studio.lingye.story.model.response.DressResponse;
import studio.lingye.story.service.ICategoryService;
import studio.lingye.story.service.IDressService;
import studio.lingye.story.util.ResponseResult;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category> implements ICategoryService {

    @Autowired
    private IDressService dressService;

    @Autowired
    private CategoryConverter categoryConverter;

    @Autowired
    private DressConverter dressConverter;

    @Override
    public ResponseResult<List<CategoryResponse.DetailResponse>> treeList(CategoryRequest.QueryRequest request) {
        // 查询分类
        QueryWrapper<Category> queryWrapper = buildQueryWrapper(request);
        List<Category> list = this.list(queryWrapper);
        Map<Long, List<Category>> parentMap = list.stream().collect(Collectors.groupingBy(Category::getCategoryParentId));
        // 查询装扮
        QueryWrapper<Dress> dressQueryWrapper = new QueryWrapper<>();
        List<Dress> dressList = dressService.list(dressQueryWrapper);
        Map<Long, List<Dress>> dressMap = dressList.stream().collect(Collectors.groupingBy(Dress::getDressCategoryId));
        // 组装
        List<Category> rootList = parentMap.get(0L);
        List<CategoryResponse.DetailResponse> tree = tree(parentMap, dressMap, rootList);
        return ResponseResult.success(tree);
    }


    private List<CategoryResponse.DetailResponse> tree(Map<Long, List<Category>> parentMap, Map<Long, List<Dress>> dressMap, List<Category> rootList) {
        if (CollUtil.isEmpty(rootList)) {
            return new ArrayList<>();
        }
        List<CategoryResponse.DetailResponse> responseList = new ArrayList<>();
        rootList.forEach(e -> {
            CategoryResponse.DetailResponse detailResponse = categoryConverter.entity2DetailResponse(e);
            List<Dress> dList = dressMap.get(e.getCategoryId());
            List<DressResponse.DetailResponse> dResponseList = dressConverter.entity2DetailResponseList(dList);
            detailResponse.setDressList(dResponseList);
            List<Category> children = parentMap.get(e.getCategoryId());
            if (CollUtil.isNotEmpty(children)) {
                List<CategoryResponse.DetailResponse> childrenResponse = tree(parentMap, dressMap, children);
                detailResponse.setChildren(childrenResponse);
            }
            responseList.add(detailResponse);
        });
        return responseList;
    }

    private QueryWrapper<Category> buildQueryWrapper(CategoryRequest.QueryRequest request) {
        QueryWrapper<Category> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(request.getCategoryType() != null, Category::getCategoryType, request.getCategoryType());
        return queryWrapper;
    }
}
