package kr.ac.kumoh.s2025112071.w26_term_backend.global.exception

import java.time.OffsetDateTime

data class ErrorResponse(
    val timestamp: OffsetDateTime = OffsetDateTime.now(),
    val status: Int,
    val error: String,
    val message: String
)
