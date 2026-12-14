package kr.ac.kumoh.s2025112071.w26_term_backend.domain.auth.controller

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import kr.ac.kumoh.s2025112071.w26_term_backend.domain.auth.dto.AuthRequest
import kr.ac.kumoh.s2025112071.w26_term_backend.domain.auth.dto.RefreshTokenRequest
import kr.ac.kumoh.s2025112071.w26_term_backend.domain.auth.dto.SupabaseTokenResponse
import kr.ac.kumoh.s2025112071.w26_term_backend.domain.auth.service.AuthService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

/**
 * 인증 컨트롤러 (강의 자료 그대로 사용, 패키지명만 변경)
 * - 프론트엔드는 Supabase 에 직접 접근하지 않고 이 API 를 통해 로그인/회원가입한다.
 * - 로그인 성공 시 access_token(API 호출용, 짧은 수명)과 refresh_token(재발급용)을 반환한다.
 */
@Tag(name = "Auth", description = "Supabase 인증 API")
@RestController
@RequestMapping("/api/v1/auth")
class AuthController(
    private val authService: AuthService
) {
    // POST /api/v1/auth/login → access_token, refresh_token
    @Operation(summary = "로그인 (JWT 발급)")
    @PostMapping("/login")
    fun login(@Valid @RequestBody request: AuthRequest): ResponseEntity<SupabaseTokenResponse> =
        ResponseEntity.ok(authService.login(request))

    // POST /api/v1/auth/signup → 201 (Confirm email 을 꺼 두었으므로 바로 로그인 가능)
    @Operation(summary = "회원가입")
    @PostMapping("/signup")
    fun signup(@Valid @RequestBody request: AuthRequest): ResponseEntity<Map<*, *>> =
        ResponseEntity.status(HttpStatus.CREATED).body(authService.signup(request))

    // POST /api/v1/auth/refresh → access_token 만료 시 refresh_token 으로 재발급
    @Operation(summary = "Access Token 재발급")
    @PostMapping("/refresh")
    fun refresh(@Valid @RequestBody request: RefreshTokenRequest): ResponseEntity<SupabaseTokenResponse> =
        ResponseEntity.ok(authService.refresh(request.refreshToken))

    // POST /api/v1/auth/logout → Supabase 세션 무효화, 204
    @Operation(summary = "로그아웃")
    @PostMapping("/logout")
    fun logout(@RequestHeader("Authorization") bearerToken: String): ResponseEntity<Void> {
        authService.logout(bearerToken)
        return ResponseEntity.noContent().build()
    }
}
