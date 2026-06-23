package com.progressoft.aiva.induction.money.transfer.presentation.web.filter;

import com.progressoft.aiva.induction.money.transfer.core.user.token.factory.UserTokenUseCaseFactory;
import lombok.AllArgsConstructor;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@AllArgsConstructor
public class SecurityConfiguration {

    private final UserTokenUseCaseFactory userTokenUseCaseFactory;

    @Bean
    public FilterRegistrationBean<TokenAuthenticationFilter> tokenAuthenticationFilter() {
        FilterRegistrationBean<TokenAuthenticationFilter> bean = new FilterRegistrationBean<>();
        bean.setFilter(new TokenAuthenticationFilter(userTokenUseCaseFactory));
        bean.addUrlPatterns("/*");
        bean.setOrder(1);
        return bean;
    }

    @Bean
    public FilterRegistrationBean<AdminAuthorizationFilter> adminAuthorizationFilter() {
        FilterRegistrationBean<AdminAuthorizationFilter> bean = new FilterRegistrationBean<>();
        bean.setFilter(new AdminAuthorizationFilter(userTokenUseCaseFactory));
        bean.addUrlPatterns("/*");
        bean.setOrder(2);
        return bean;
    }

    @Bean
    public FilterRegistrationBean<CustomerAuthorizationFilter> customerAuthorizationFilter() {
        FilterRegistrationBean<CustomerAuthorizationFilter> bean = new FilterRegistrationBean<>();
        bean.setFilter(new CustomerAuthorizationFilter(userTokenUseCaseFactory));
        bean.addUrlPatterns("/*");
        bean.setOrder(3);
        return bean;
    }
}
