package com.mercadolivre.teste_tecnico.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import com.mercadolivre.teste_tecnico.model.UserModel;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class Auth {
    @Bean
    public UserDetailsService userDetailsService() {
        
        UserModel staticUser = new UserModel("meliuser", "meli123", "USER");

        UserDetails userDetails = User.withDefaultPasswordEncoder()
                .username(staticUser.getUsername())
                .password(staticUser.getPassword())
                .roles(staticUser.getRole())
                .build();

        return new InMemoryUserDetailsManager(userDetails);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http ) throws Exception {
        http
            .authorizeHttpRequests(authorize -> authorize
                .anyRequest( ).authenticated()
            )
            .httpBasic(withDefaults( ))
            .csrf(csrf -> csrf.disable());

        return http.build( );
    }
}
