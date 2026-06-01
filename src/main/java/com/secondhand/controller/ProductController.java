package com.secondhand.controller;

import com.secondhand.entity.Product;
import com.secondhand.service.ProductService;
import com.secondhand.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.PostConstruct;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    // 🔥 🔥 🔥 只用项目根目录的绝对路径（修复核心）
    private final String uploadPath = System.getProperty("user.dir") + File.separator + "uploads";

    // 确保上传目录存在
    @PostConstruct
    public void init() {
        File dir = new File(uploadPath);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    /**
     * 图片上传接口
     */
    @PostMapping("/upload")
    public Result<String> uploadImage(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return Result.error("请选择要上传的文件");
        }

        // 检查文件类型
        String originalFilename = file.getOriginalFilename();
        String contentType = file.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            return Result.error("只能上传图片文件");
        }

        try {
            // 生成唯一文件名
            String ext = "";
            if (originalFilename != null && originalFilename.contains(".")) {
                ext = originalFilename.substring(originalFilename.lastIndexOf("."));
            }
            String newFileName = UUID.randomUUID().toString().replace("-", "") + ext;

            // 按日期分目录
            String datePath = new SimpleDateFormat("yyyy/MM/dd").format(new Date());
            File targetDir = new File(uploadPath + File.separator + datePath);
            if (!targetDir.exists()) {
                targetDir.mkdirs();
            }

            // 保存文件
            File destFile = new File(targetDir, newFileName);
            file.transferTo(destFile);

            // 返回访问路径
            String fileUrl = "/api/uploads/" + datePath + "/" + newFileName;
            return Result.success(fileUrl);

        } catch (IOException e) {
            e.printStackTrace();
            return Result.error("上传失败: " + e.getMessage());
        }
    }

    /**
     * 添加商品（调用原有 Service）
     */
    @PostMapping("/add")
    public Result<?> addProduct(@RequestBody Product product) {
        return productService.addProduct(product);
    }

    /**
     * 下架商品（调用原有 Service）
     */
    @PostMapping("/off")
    public Result<?> offProduct(@RequestParam Long id) {
        return productService.offProduct(id);
    }

    /**
     * 获取商品列表（调用原有 Service）
     */
    @GetMapping("/list")
    public Result<List<Product>> getProductList() {
        return productService.getPublishList();
    }

    /**
     * 搜索商品（调用原有 Service）
     */
    @GetMapping("/search")
    public Result<List<Product>> search(@RequestParam String keyword) {
        return productService.search(keyword);
    }

}