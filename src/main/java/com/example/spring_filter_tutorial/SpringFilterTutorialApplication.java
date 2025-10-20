package com.example.spring_filter_tutorial;

import com.example.spring_filter_tutorial.filter.MyCustomHeaderFilter;
import jakarta.servlet.FilterRegistration;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.core.Ordered;

@SpringBootApplication
@RequiredArgsConstructor
public class SpringFilterTutorialApplication {

	private final ApplicationContext applicationContext;

	public static void main(String[] args) {
		SpringApplication.run(SpringFilterTutorialApplication.class, args);
	}

	FilterRegistrationBean<MyCustomHeaderFilter> myCustomHeaderFilterFilterRegistrationBean(MyCustomHeaderFilter myCustomHeaderFilter){
		FilterRegistrationBean<MyCustomHeaderFilter> registrationBean = new FilterRegistrationBean<>();

		if (applicationContext.containsBean("headersLoggingFilter")) {
			registrationBean.setOrder(1); // After HeadersLoggingFilter
		} else {
			registrationBean.setOrder(Ordered.LOWEST_PRECEDENCE); // First filter if HeadersLoggingFilter is not present
		}

		return registrationBean;
	}
}
