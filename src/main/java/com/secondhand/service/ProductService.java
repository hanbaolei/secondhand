package com.secondhand.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.secondhand.entity.Product;
import com.secondhand.util.Result;
import java.util.List;

public interface ProductService extends IService<Product> {
    Result<?> addProduct(Product product);
    Result<?> offProduct(Long id);
    Result<List<Product>> getPublishList();
    Result<List<Product>> search(String keyword);
    Result<?> auditProduct(Long id, Integer status);
}