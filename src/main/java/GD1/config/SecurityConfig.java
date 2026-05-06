package GD1.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

//    @Bean
//    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//
//        http
//            .csrf(csrf -> csrf.disable())
//
//            //PHÂN QUYỀN Ở ĐÂY
//            .authorizeHttpRequests(auth -> auth
//                .requestMatchers("/admin/**").hasRole("ADMIN")
//                .anyRequest().permitAll()
//            )
//
//            // không dùng form login mặc định
//            .formLogin(login -> login.disable())
//
//            //  không dùng logout mặc định
//            .logout(logout -> logout.disable());
//
//        return http.build();
//    }
	@Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/admin/**").permitAll()
                .anyRequest().permitAll()
            )

            .formLogin(login -> login.disable())
            .logout(logout -> logout.disable());

        return http.build();
    }
}
