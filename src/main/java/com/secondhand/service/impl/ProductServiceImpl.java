package com.secondhand.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.secondhand.entity.Comment;
import com.secondhand.entity.Product;
import com.secondhand.mapper.ProductMapper;
import com.secondhand.service.CommentService;
import com.secondhand.service.ProductService;
import com.secondhand.util.Result;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class ProductServiceImpl extends ServiceImpl<ProductMapper, Product> implements ProductService {

    // 注入评价服务
    @Resource
    private CommentService commentService;

    @Override
    public Result<?> addProduct(Product product) {
        product.setStatus(0); // 待审核
        save(product);
        return Result.success("商品提交成功，等待管理员审核");
    }

    @Override
    public Result<?> offProduct(Long id) {
        Product p = getById(id);
        if (p == null) return Result.error("商品不存在");
        p.setStatus(2); // 下架
        updateById(p);
        return Result.success("下架成功");
    }

    @Override
    public Result<List<Product>> getPublishList() {
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Product::getStatus, 1);
        List<Product> list = list(wrapper);

        // ================== 加入评价显示 ==================
        for (Product product : list) {
            LambdaQueryWrapper<Comment> commentWrapper = new LambdaQueryWrapper<>();
            commentWrapper.eq(Comment::getProductId, product.getId());
            List<Comment> comments = commentService.list(commentWrapper);

            if (!comments.isEmpty()) {
                double pAvg = comments.stream().mapToInt(Comment::getProductScore).average().orElse(0);
                double sAvg = comments.stream().mapToInt(Comment::getServiceScore).average().orElse(0);
                product.setAvgProductScore(pAvg);
                product.setAvgServiceScore(sAvg);
            } else {
                product.setAvgProductScore(0.0);
                product.setAvgServiceScore(0.0);
            }
        }
        // ===================================================

        return Result.success(list);
    }

    @Override
    public Result<List<Product>> search(String keyword) {
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(Product::getProductName, keyword).eq(Product::getStatus, 1);
        List<Product> list = list(wrapper);

        // ================== 搜索结果也显示评价 ==================
        for (Product product : list) {
            LambdaQueryWrapper<Comment> commentWrapper = new LambdaQueryWrapper<>();
            commentWrapper.eq(Comment::getProductId, product.getId());
            List<Comment> comments = commentService.list(commentWrapper);

            if (!comments.isEmpty()) {
                double pAvg = comments.stream().mapToInt(Comment::getProductScore).average().orElse(0);
                double sAvg = comments.stream().mapToInt(Comment::getServiceScore).average().orElse(0);
                product.setAvgProductScore(pAvg);
                product.setAvgServiceScore(sAvg);
            } else {
                product.setAvgProductScore(0.0);
                product.setAvgServiceScore(0.0);
            }
        }
        // ======================================================

        return Result.success(list);
    }

    @Override
    public Result<?> auditProduct(Long id, Integer status) {
        Product p = getById(id);
        if (p == null) return Result.error("商品不存在");
        p.setStatus(status);
        updateById(p);
        return Result.success("审核完成");
    }
}