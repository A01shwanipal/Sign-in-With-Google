package in.sp.main.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig
{
//	@Bean
//	public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception
//	{
//		httpSecurity
//			.authorizeHttpRequests()
//				.requestMatchers("/", "/login", "/oauth2/**").permitAll()
//				.anyRequest().authenticated()
//				.and()
//			.oauth2Login()
//				.loginPage("/login")
//				.defaultSuccessUrl("/profile")
//				.and()
//			.logout()
//				.logoutUrl("/logout")
//				.logoutSuccessUrl("/login")
//				.invalidateHttpSession(true)
//				.deleteCookies("JSESSIONID", "auth_code", "refreshToken", "Authorization")
//				.permitAll();
//		
//		return httpSecurity.build();
//	}
	
	
	
//	@Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http
//            .authorizeHttpRequests(auth -> auth
//                .requestMatchers("/", "/login").permitAll()
//                .anyRequest().authenticated()
//            )
//            .oauth2Login(oauth2 -> oauth2
//                // login hone ke baad yaha redirect karega
//                .defaultSuccessUrl("/profile", true)
//            )
//            .logout(logout -> logout
//                .logoutSuccessUrl("/login").permitAll()
//            );
//
//        return http.build();
//    }
	
	
	
	
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
	    http
	    .cors(cors -> {})              // ⭐ ADD THIS
        .csrf(csrf -> csrf.disable())

	        .authorizeHttpRequests(auth -> auth
	        		.requestMatchers("/", "/login", "/oauth2/**", "/user").permitAll()
	            .anyRequest().authenticated()
	        )

	        .oauth2Login(oauth2 -> oauth2
	        	    .defaultSuccessUrl("http://localhost:3000/vendor/dashboard", true)
	        	)

	        .logout(logout -> logout
	            .logoutUrl("/logout")
	            .permitAll()
	        );

	    return http.build();
	}
	
	
	
}





