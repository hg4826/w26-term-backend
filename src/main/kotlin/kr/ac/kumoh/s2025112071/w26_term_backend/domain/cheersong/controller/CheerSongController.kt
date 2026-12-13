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

@Tag(name = "CheerSongs", description = "삼성 라이온즈 선수 응원가 관리 API")
@RestController
@RequestMapping("/api/v1/cheer-songs")
class CheerSongController(
    private val cheerSongService: CheerSongService
) {
    @Operation(summary = "응원가 등록")
    @PostMapping
    fun createCheerSong(
        @AuthenticationPrincipal jwt: Jwt,
        @Valid @RequestBody request: CreateCheerSongRequest
    ): ResponseEntity<CheerSongResponse> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.status(HttpStatus.CREATED).body(cheerSongService.createCheerSong(userId, request))
    }

    @Operation(summary = "응원가 조회")
    @GetMapping("/{id}")
    fun getCheerSong(
        @AuthenticationPrincipal jwt: Jwt,
        @PathVariable id: UUID
    ): ResponseEntity<CheerSongResponse> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.ok(cheerSongService.getCheerSong(userId, id))
    }

    @Operation(summary = "전체 조회")
    @GetMapping
    fun getAllCheerSongs(
        @AuthenticationPrincipal jwt: Jwt
    ): ResponseEntity<List<CheerSongResponse>> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.ok(cheerSongService.getAllCheerSongs(userId))
    }

    @Operation(summary = "선수 이름 검색")
    @GetMapping("/search")
    fun searchByPlayerName(
        @AuthenticationPrincipal jwt: Jwt,
        @RequestParam playerName: String
    ): ResponseEntity<List<CheerSongResponse>> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.ok(cheerSongService.searchByPlayerName(userId, playerName))
    }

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
