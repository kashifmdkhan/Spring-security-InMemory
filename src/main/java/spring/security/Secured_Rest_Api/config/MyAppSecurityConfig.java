package spring.security.Secured_Rest_Api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class MyAppSecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public InMemoryUserDetailsManager inMemoryUsers() {
        UserDetails user1 = User.builder()
                .username("kashif")
                .password(passwordEncoder().encode("kashif@1"))
                .roles("ADMIN")
                .build();

        UserDetails user2 = User.builder()
                .username("adil")
                .password(passwordEncoder().encode("adil@1"))
                .roles("STUDENT")
                .build();

        UserDetails user3 = User.builder()
                .username("hassan")
                .password(passwordEncoder().encode("hassan@1"))
                .roles("MANAGER")
                .build();

        return  new InMemoryUserDetailsManager(user1,user2,user3);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.authorizeHttpRequests( (req) ->
            req.requestMatchers("/public/**").permitAll()
                    .requestMatchers("/admin/**").hasRole("ADMIN")
                    .requestMatchers("/student/**").hasAnyRole("STUDENT","ADMIN")
                    .requestMatchers("/manager/**").hasRole("MANAGER")

                    .anyRequest().authenticated()).httpBasic(Customizer.withDefaults())
                .formLogin(Customizer.withDefaults());
        return http.build();
    }
}
