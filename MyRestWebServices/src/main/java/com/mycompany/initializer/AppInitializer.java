package com.mycompany.initializer;

import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.context.ContextLoaderListener;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import com.mycompany.config.AppConfig;
import com.mycompany.config.OpenAPIConfig;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRegistration;

public class AppInitializer implements WebApplicationInitializer {

	@Override
	public void onStartup(ServletContext servletContext) throws ServletException {

		AnnotationConfigWebApplicationContext context = new AnnotationConfigWebApplicationContext();
		context.register(org.springdoc.webmvc.ui.SwaggerConfig.class,
				org.springdoc.core.properties.SwaggerUiConfigProperties.class,
				org.springdoc.core.properties.SwaggerUiOAuthProperties.class,
				org.springdoc.webmvc.core.configuration.SpringDocWebMvcConfiguration.class,
				org.springdoc.webmvc.core.configuration.MultipleOpenApiSupportConfiguration.class,
				org.springdoc.core.configuration.SpringDocConfiguration.class,
				org.springdoc.core.properties.SpringDocConfigProperties.class,
				org.springframework.boot.autoconfigure.jackson.JacksonAutoConfiguration.class, AppConfig.class,
				OpenAPIConfig.class);

		servletContext.addListener(new ContextLoaderListener(context));
		ServletRegistration.Dynamic dispatcher = servletContext.addServlet("dispatcher",
				new DispatcherServlet(context));
		dispatcher.setLoadOnStartup(1);
		dispatcher.addMapping("/");
	}
}
