package com.mycompany.config;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenAPIConfig {
	@Bean
	public OpenAPI customOpenAPI() {
		return new OpenAPI().info(new Info().title("My Service API")
				.description("REST API documentation for My Service (non-Boot on JBoss/WildFly)").version("v3"));
	}
	 @Bean
	 public GroupedOpenApi personApi() {
		   String paths[] = {"/person/**"};
	        return GroupedOpenApi.builder()
	                .group("person-api")
	                .pathsToMatch(paths)
	                .build();
	  }
	 @Bean
	 public GroupedOpenApi helloApi() {
		   String paths[] = {"/hello/**"};
		 return GroupedOpenApi.builder().group("hello-api").pathsToMatch(paths).build();
	 }
}
