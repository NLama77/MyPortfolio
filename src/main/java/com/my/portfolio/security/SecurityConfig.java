package com.my.portfolio.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@Configuration
public class SecurityConfig {

    // applying securities to the endpoints
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
        http.authorizeHttpRequests(configurer ->
                configurer
                        .requestMatchers("/").permitAll()                   // this should be accessed by anyone
                        .requestMatchers("/contact").permitAll()            // this should be accessed by anyone
                        .requestMatchers("/css/**", "/js/**","/images/**", "/webjars/**").permitAll()
                        .requestMatchers("/admin/**").hasRole("ADMIN")      // this should be accessed by Admin
                        .requestMatchers("/saveProject").hasRole("ADMIN")   // this should be accessed by Admin
                        .requestMatchers("/saveSkill").hasRole("ADMIN")    // this should be accessed by Admin
                        .requestMatchers("/deleteProject").hasRole("ADMIN")
                        .requestMatchers("/deleteSkill").hasRole("ADMIN")
                        .requestMatchers("/deleteExperience").hasRole("ADMIN")
                        .anyRequest().authenticated()
        )
                .sessionManagement(session ->
                        session
                                .sessionCreationPolicy(SessionCreationPolicy.ALWAYS))
                .formLogin(form ->
                        form
                                .loginPage("/showMyLoginPage") // this is my custom login page for the Admin page
                                .loginProcessingUrl("/authenticateTheUser")
                                .permitAll()
                )
                .logout(logout -> logout
                        .logoutSuccessUrl("/")
                        .permitAll())
                .exceptionHandling(configurer ->
                        configurer
                                .accessDeniedPage("/access-denied"));

        return http.build();
    }

    // queries to find the username and the role
    @Bean
    public JdbcUserDetailsManager userDetailsManager(DataSource dataSource){

        JdbcUserDetailsManager manager = new JdbcUserDetailsManager(dataSource);

        //Query to find the User
        manager.setUsersByUsernameQuery(
                "select user_id, pw, active from members where user_id=?"
        );

        //Query to find the roles
        manager.setAuthoritiesByUsernameQuery(
                "select user_id, role from roles where user_id=?"
        );

        return manager;
    }
}
