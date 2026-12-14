package kr.ac.kumoh.s2025112071.w26_term_backend.global.exception

import java.time.OffsetDateTime

/**
 * 공통 오류 응답 형식 (강의 자료 그대로 사용)
 * - 프론트엔드는 message 필드를 화면(토스트/폼 오류)에 그대로 표시한다.
 */
data class ErrorResponse(
    val timestamp: OffsetDateTime = OffsetDateTime.now(),
    val status: Int,
    val error: String,
    val message: String
)
