package kr.ac.kumoh.s2025112071.w26_term_backend.global.config

import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.config.annotation.web.invoke
import org.springframework.security.config.http.SessionCreationPolicy
import org.springframework.security.web.SecurityFilterChain
import org.springframework.web.cors.CorsConfiguration
import org.springframework.web.cors.CorsConfigurationSource
import org.springframework.web.cors.UrlBasedCorsConfigurationSource

/**
 * Spring Security 설정 (강의 자료 그대로 사용)
 * - 세션 없이(STATELESS) JWT 로만 인증하는 OAuth2 Resource Server 구성
 * - JWT 서명은 Supabase JWKS(ES256)로 검증 (application-supabase.yml)
 */
@Configuration
@EnableWebSecurity
class SecurityConfig(
    @Value($$"${cors.origin}") private val corsOrigin: String
) {
    @Bean
    fun filterChain(http: HttpSecurity): SecurityFilterChain {
        http {
            // 프론트엔드(Vercel) 주소에서 오는 요청만 허용
            cors {
                configurationSource = corsConfigurationSource()
            }
            // REST API + JWT 방식이므로 CSRF, 세션, 폼 로그인은 사용하지 않음
            csrf { disable() }
            sessionManagement {
                sessionCreationPolicy = SessionCreationPolicy.STATELESS
            }
            httpBasic { disable() }
            formLogin { disable() }
            logout { disable() }

            // 인증(로그인/회원가입/재발급)과 API 문서는 누구나, 나머지는 인증 필요
            authorizeHttpRequests {
                authorize("/api/v1/auth/**", permitAll)
                authorize("/scalar/**", permitAll)
                authorize("/v3/api-docs/**", permitAll)
                authorize(anyRequest, authenticated)
            }
            // Authorization: Bearer <access_token> 을 검증
            oauth2ResourceServer {
                jwt { }
            }
        }
        return http.build()
    }

    // CORS_ORIGIN 환경 변수(콤마로 여러 개 가능)를 허용 Origin 으로 등록
    @Bean
    fun corsConfigurationSource(): CorsConfigurationSource {
        val configuration = CorsConfiguration().apply {
            allowedOrigins = corsOrigin.split(",").map { it.trim() }
            allowedMethods = listOf("GET", "POST", "PUT", "DELETE", "OPTIONS")
            allowedHeaders = listOf("*")
            allowCredentials = true
        }
        return UrlBasedCorsConfigurationSource().apply {
            registerCorsConfiguration("/**", configuration)
        }
    }
}
