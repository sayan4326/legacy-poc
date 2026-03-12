package com.mycompany.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@ComponentScan(basePackages = { "com.mycompany.controller","com.mycompany.service" })
@EnableWebMvc
public class AppConfig implements WebMvcConfigurer {

	@Override
	public void addResourceHandlers(ResourceHandlerRegistry registry) {
	    registry.addResourceHandler("/swagger-ui/**")
	        .addResourceLocations("classpath:/META-INF/resources/webjars/swagger-ui/5.30.1/")
	        .setCachePeriod(0)
	        .resourceChain(true)
	        .addResolver(new org.springframework.web.servlet.resource.PathResourceResolver());
	}

}
