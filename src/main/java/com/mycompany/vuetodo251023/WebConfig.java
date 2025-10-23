package com.mycompany.vuetodo251023;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
// CORS(서로 다른 출처 간의 요청 허용)를 설정하는 코드
// 특히 이건 단순한 웹 서버(Spring Security가 없는 경우)에서 사용됨
public class WebConfig {
	
	@Bean
	public WebMvcConfigurer corsConfigurer() {
		return new WebMvcConfigurer() {

			@Override
			public void addCorsMappings(CorsRegistry registry) {
				registry.addMapping("/**")
						.allowedOrigins("http://localhost:8081")
						.allowedMethods("GET", "POST", "PUT", "DELETE")
//						.allowCredentials(true) // 로그인 인증 시 필요
						;
			}
		};
		
	}

}
