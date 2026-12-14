package kr.ac.kumoh.s2025112071.w26_term_backend.domain.cheersong.controller

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import kr.ac.kumoh.s2025112071.w26_term_backend.domain.cheersong.dto.CheerSongResponse
import kr.ac.kumoh.s2025112071.w26_term_backend.domain.cheersong.dto.CreateCheerSongRequest
import kr.ac.kumoh.s2025112071.w26_term_backend.domain.cheersong.dto.UpdateCheerSongRequest
import kr.ac.kumoh.s2025112071.w26_term_backend.domain.cheersong.service.CheerSongService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.web.bind.annotation.*
import java.util.*

/**
 * 응원가 REST 컨트롤러 (/api/v1/cheer-songs)
 * - SecurityConfig 에 의해 모든 요청은 Bearer 토큰(JWT) 인증이 필요하다.
 * - @AuthenticationPrincipal 로 검증된 JWT 를 받아 sub(사용자 ID)를 꺼낸다.
 */
@Tag(name = "CheerSongs", description = "삼성 라이온즈 선수 응원가 관리 API")
@RestController
@RequestMapping("/api/v1/cheer-songs")
class CheerSongController(
    private val cheerSongService: CheerSongService
) {
    // POST /api/v1/cheer-songs → 201 Created
    @Operation(summary = "응원가 등록")
    @PostMapping
    fun createCheerSong(
        @AuthenticationPrincipal jwt: Jwt,
        @Valid @RequestBody request: CreateCheerSongRequest
    ): ResponseEntity<CheerSongResponse> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.status(HttpStatus.CREATED).body(cheerSongService.createCheerSong(userId, request))
    }

    // GET /api/v1/cheer-songs/{id} → 200 OK / 404
    @Operation(summary = "응원가 조회")
    @GetMapping("/{id}")
    fun getCheerSong(
        @AuthenticationPrincipal jwt: Jwt,
        @PathVariable id: UUID
    ): ResponseEntity<CheerSongResponse> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.ok(cheerSongService.getCheerSong(userId, id))
    }

    // GET /api/v1/cheer-songs → 200 OK (내 응원가 목록)
    @Operation(summary = "전체 조회")
    @GetMapping
    fun getAllCheerSongs(
        @AuthenticationPrincipal jwt: Jwt
    ): ResponseEntity<List<CheerSongResponse>> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.ok(cheerSongService.getAllCheerSongs(userId))
    }

    // GET /api/v1/cheer-songs/search?playerName=영웅
    @Operation(summary = "선수 이름 검색")
    @GetMapping("/search")
    fun searchByPlayerName(
        @AuthenticationPrincipal jwt: Jwt,
        @RequestParam playerName: String
    ): ResponseEntity<List<CheerSongResponse>> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.ok(cheerSongService.searchByPlayerName(userId, playerName))
    }

    // PUT /api/v1/cheer-songs/{id} → 200 OK
    @Operation(summary = "응원가 수정")
    @PutMapping("/{id}")
    fun updateCheerSong(
        @AuthenticationPrincipal jwt: Jwt,
        @PathVariable id: UUID,
        @Valid @RequestBody request: UpdateCheerSongRequest
    ): ResponseEntity<CheerSongResponse> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.ok(cheerSongService.updateCheerSong(userId, id, request))
    }

    // DELETE /api/v1/cheer-songs/{id} → 204 No Content
    @Operation(summary = "응원가 삭제")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteCheerSong(
        @AuthenticationPrincipal jwt: Jwt,
        @PathVariable id: UUID
    ) {
        val userId = UUID.fromString(jwt.subject)
        cheerSongService.deleteCheerSong(userId, id)
    }
}
