package com.config;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class DispatcherServlet extends AbstractAnnotationConfigDispatcherServletInitializer {

	@Override
	protected Class<?>[] getRootConfigClasses() {
		return null;
	}

	@Override
	protected Class<?>[] getServletConfigClasses() {
		Class[] cfg = {Config.class};
		return cfg;
	}

	@Override
	protected String[] getServletMappings() {
		String[] mappings = {"/trc/*"};
		return mappings;
	}

}
