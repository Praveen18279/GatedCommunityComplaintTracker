package com.config;

import java.util.Properties;

import javax.sql.DataSource;

import org.hibernate.SessionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

@Configuration
@ComponentScan(basePackages="com")
@EnableWebMvc
@EnableTransactionManagement
public class Config {
	
	@Bean
	public LocalSessionFactoryBean sessionFactory() {
		 LocalSessionFactoryBean sessionFactoryBean = new LocalSessionFactoryBean();
		 sessionFactoryBean.setDataSource(getDataSource());
		 sessionFactoryBean.setPackagesToScan("com");
		 return sessionFactoryBean;
	}
	
	
	
	

	 @Bean
	    public DataSource getDataSource() {
	        DriverManagerDataSource ds = new DriverManagerDataSource();
	        ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
	        ds.setUrl("jdbc:mysql://localhost:3306/gc_project");
	        ds.setUsername("root");
	        ds.setPassword("root");
	        return ds;
	    }

	@Bean
	public InternalResourceViewResolver internalResourceViewResolver() {
		InternalResourceViewResolver irvr = new InternalResourceViewResolver();
		irvr.setPrefix("/WEB-INF/views/");
		irvr.setSuffix(".jsp");
		return irvr;
	}
	
	 @Bean
	    public HibernateTransactionManager transactionManager(SessionFactory sessionFactory) {
	        return new HibernateTransactionManager(sessionFactory);
	    }
}
