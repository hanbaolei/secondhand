package com.secondhand.util;

import com.google.code.kaptcha.impl.DefaultKaptcha;
import com.secondhand.entity.VerifyCode;
import com.secondhand.mapper.VerifyCodeMapper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletResponse;
import java.awt.image.BufferedImage;
import java.io.OutputStream;
import java.time.LocalDateTime;

@Component
public class VerifyCodeUtil {

    @Resource
    private DefaultKaptcha defaultKaptcha;

    @Resource
    private VerifyCodeMapper verifyCodeMapper;

    public void generateCode(HttpServletResponse response) {
        try {
            // 生成4位验证码
            String code = defaultKaptcha.createText();
            // 存入数据库
            VerifyCode vc = new VerifyCode();
            vc.setCode(code);
            verifyCodeMapper.insert(vc);

            // 输出图片
            BufferedImage image = defaultKaptcha.createImage(code);
            response.setContentType("image/jpeg");
            OutputStream os = response.getOutputStream();
            ImageIO.write(image, "jpg", os);
            os.flush();
            os.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}