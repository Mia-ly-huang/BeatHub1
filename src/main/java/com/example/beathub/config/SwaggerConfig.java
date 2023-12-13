//package com.example.beathub.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import springfox.documentation.builders.ApiInfoBuilder;
//import springfox.documentation.builders.PathSelectors;
//import springfox.documentation.builders.RequestHandlerSelectors;
//import springfox.documentation.service.Contact;
//import springfox.documentation.spi.DocumentationType;
//import springfox.documentation.spring.web.plugins.Docket;
//
//
//@Configuration
//public class SwaggerConfig {
//    @Bean
//    Docket docket(){
//        return new Docket(DocumentationType.OAS_30)
//                .select()
//                .apis(RequestHandlerSelectors.basePackage("com.example.beathub.controller"))
//                .paths(PathSelectors.any())
//                .build()
//                .apiInfo(
//                        new ApiInfoBuilder()
//                                .description("接口文档")
//                                .contact(new Contact("crc","https://springdoc.com/docs","9999@qq.com"))
//                                .version("v1.0")
//                                .title("API 测试文档")
//                                .license("Apache 2.0")
//                                .licenseUrl("http://www.apche.org/licenses/LICENSE-2.0")
//                                .build()
//                );
//    }
//
//}
