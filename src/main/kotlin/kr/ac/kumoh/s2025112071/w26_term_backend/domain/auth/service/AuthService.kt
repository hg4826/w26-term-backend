package kr.ac.kumoh.s2025112071.w26_term_backend.domain.auth.service

import kr.ac.kumoh.s2025112071.w26_term_backend.domain.auth.dto.AuthRequest
import kr.ac.kumoh.s2025112071.w26_term_backend.domain.auth.dto.SupabaseTokenResponse
import org.springframework.beans.factory.annotation.Value
import org.springframework.http.MediaType
import org.springframework.stereotype.Service
import org.springframework.web.client.RestClient

/**
 * Supabase Auth REST API 호출 서비스 (강의 자료 그대로 사용)
 * - RestClient 에 SUPABASE_URL 과 SUPABASE_PUBLISHABLE_KEY(apikey 헤더)를 기본값으로 설정
 */
@Service
class AuthService(
    @Value($$"${supabase.url}") supabaseUrl: String,
    @Value($$"${supabase.publishable-key}") publishableKey: String
) {
    private val restClient = RestClient.builder()
        .baseUrl(supabaseUrl)
        .defaultHeader("apikey", publishableKey)
        .defaultHeader("Content-Type", MediaType.APPLICATION_JSON_VALUE)
        .build()

    // 이메일/비밀번호 로그인: grant_type=password
    fun login(request: AuthRequest): SupabaseTokenResponse =
        restClient.post()
            .uri("/auth/v1/token?grant_type=password")
            .body(
                mapOf(
                    "email" to request.email,
                    "password" to request.password
                )
            )
            .retrieve()
            .body(SupabaseTokenResponse::class.java)
            ?: throw IllegalStateException("Supabase 로그인 응답이 비어 있습니다.")

    // 회원가입: /auth/v1/signup
    fun signup(request: AuthRequest): Map<*, *> =
        restClient.post()
            .uri("/auth/v1/signup")
            .body(
                mapOf(
                    "email" to request.email,
                    "password" to request.password
                )
            )
            .retrieve()
            .body(Map::class.java)
            ?: throw IllegalStateException("Supabase 회원가입 응답이 비어 있습니다.")

    // 토큰 재발급: grant_type=refresh_token
    fun refresh(refreshToken: String): SupabaseTokenResponse =
        restClient.post()
            .uri("/auth/v1/token?grant_type=refresh_token")
            .body(mapOf("refresh_token" to refreshToken))
            .retrieve()
            .body(SupabaseTokenResponse::class.java)
            ?: throw IllegalStateException("Supabase 토큰 갱신 응답이 비어 있습니다.")

    // 로그아웃: 사용자의 access_token 으로 세션 종료
    fun logout(bearerToken: String) {
        restClient.post()
            .uri("/auth/v1/logout")
            .header("Authorization", bearerToken)
            .retrieve()
            .toBodilessEntity()
    }
}
