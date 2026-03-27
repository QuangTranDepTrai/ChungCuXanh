package com.example.chungcumanager.config;

import com.example.chungcumanager.entity.CanHo;
import com.example.chungcumanager.repository.CanHoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@RequiredArgsConstructor
public class WebConfig implements WebMvcConfigurer {

    private final CanHoRepository canHoRepository;

    @Override
    public void addFormatters(FormatterRegistry registry) {
        // Cho phép Thymeleaf select binding CanHo từ id string
        registry.addConverter(new Converter<String, CanHo>() {
            @Override
            public CanHo convert(String source) {
                if (source == null || source.isBlank()) return null;
                try {
                    return canHoRepository.findById(Integer.parseInt(source)).orElse(null);
                } catch (NumberFormatException e) {
                    return null;
                }
            }
        });
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Serve ảnh upload từ thư mục static/uploads
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("classpath:/static/uploads/",
                        "file:src/main/resources/static/uploads/");
    }
}
