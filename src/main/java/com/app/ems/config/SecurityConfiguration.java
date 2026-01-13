package com.app.ems.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                // 1. SPECIFIC: Public pages
                .requestMatchers("/registration**", "/login", "/css/**", "/js/**").permitAll() 
                
                // 2. SPECIFIC: Role-based protection
                .requestMatchers("/deleteEmployee/**").hasRole("ADMIN")
                
                // 3. GENERAL: Catch-all (This MUST be last)
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .defaultSuccessUrl("/", true)
                .permitAll()
            )
            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout") 
                .invalidateHttpSession(true)
                .clearAuthentication(true)
                .permitAll());
                
        return http.build();
    }

    /* NOTE: I removed the InMemoryUserDetailsManager bean. 
       Spring will now automatically use your UserServiceImpl 
       because it is the only UserDetailsService bean left.
    */
}