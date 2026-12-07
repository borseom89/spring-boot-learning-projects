package com.weapon.filterDemo.configuaration;

import com.weapon.filterDemo.filters.DummyFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FilterConfig {
    @Bean
    public FilterRegistrationBean<DummyFilter> c() {
        FilterRegistrationBean<DummyFilter> dummyFilterFilterRegistrationBean = new FilterRegistrationBean<>();

        dummyFilterFilterRegistrationBean.setFilter(new DummyFilter());

        return dummyFilterFilterRegistrationBean;
    }
}
