package com.sri.srimcpserver;

import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.Banner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SriMcpServerApplication {

    public static void main(String[] args) {
        System.setOut(System.err);

        SpringApplication app = new SpringApplication(SriMcpServerApplication.class);
        app.setWebApplicationType(WebApplicationType.NONE);
        app.setBannerMode(Banner.Mode.OFF);
        app.run(args);
    }

    @Bean
    public ToolCallbackProvider sessionToolsRegistration(SessionTools sessionTools) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(sessionTools) // This forces Spring to find @Tool in your component
                .build();
    }

}