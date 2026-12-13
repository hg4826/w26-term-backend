package kr.ac.kumoh.s2025112071.w26_term_backend.domain.cheersong.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.Max
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern
import kr.ac.kumoh.s2025112071.w26_term_backend.domain.cheersong.entity.CheerSong
import java.time.OffsetDateTime
import java.util.UUID

@Schema(description = "응원가 등록 요청")
data class CreateCheerSongRequest(
    @field:NotBlank(message = "선수 이름은 필수입니다.")
    @field:Schema(description = "선수 이름", example = "김영웅")
    val playerName: String,

    @field:NotBlank(message = "팀 이름은 필수입니다.")
    @field:Schema(description = "소속 팀", example = "삼성 라이온즈")
    val team: String = "삼성 라이온즈",

    @field:NotBlank(message = "포지션은 필수입니다.")
    @field:Pattern(regexp = "^(투수|포수|내야수|외야수)$", message = "포지션은 투수, 포수, 내야수, 외야수 중 하나여야 합니다.")
    @field:Schema(description = "포지션 (투수/포수/내야수/외야수)", example = "내야수")
    val playerPosition: String,

    @field:Min(0) @field:Max(999)
    @field:Schema(description = "등번호 (0~999)", example = "30")
    val backNumber: Int,

    @field:Min(1) @field:Max(5)
    @field:Schema(description = "선호도 (1~5)", example = "5")
    val rating: Int,

    @field:NotBlank(message = "응원가 가사는 필수입니다.")
    @field:Schema(description = "응원가 가사", example = "오오오 김영웅! 삼성의 영웅!")
    val lyrics: String,

    @field:Pattern(regexp = "^https?://.*", message = "이미지 URL은 http:// 또는 https://로 시작해야 합니다.")
    @field:Schema(description = "선수 프로필 이미지 URL (선택)", example = "https://example.com/player.jpg")
    val imageUrl: String? = null
) {
    fun toEntity(userId: UUID) = CheerSong(
        userId = userId,
        playerName = playerName,
        team = team,
        playerPosition = playerPosition,
        backNumber = backNumber,
        rating = rating,
        lyrics = lyrics,
        imageUrl = imageUrl?.ifBlank { null }
    )
}

@Schema(description = "응원가 수정 요청")
data class UpdateCheerSongRequest(
    @field:NotBlank(message = "선수 이름은 필수입니다.")
    @field:Schema(example = "이재현")
    val playerName: String,

    @field:NotBlank(message = "팀 이름은 필수입니다.")
    @field:Schema(example = "삼성 라이온즈")
    val team: String,

    @field:NotBlank(message = "포지션은 필수입니다.")
    @field:Pattern(regexp = "^(투수|포수|내야수|외야수)$", message = "포지션은 투수, 포수, 내야수, 외야수 중 하나여야 합니다.")
    @field:Schema(example = "내야수")
    val playerPosition: String,

    @field:Min(0) @field:Max(999)
    @field:Schema(example = "7")
    val backNumber: Int,

    @field:Min(1) @field:Max(5)
    @field:Schema(example = "4")
    val rating: Int,

    @field:NotBlank(message = "응원가 가사는 필수입니다.")
    @field:Schema(example = "유격수 이재현 날아올라라!")
    val lyrics: String,

    @field:Pattern(regexp = "^https?://.*", message = "이미지 URL은 http:// 또는 https://로 시작해야 합니다.")
    @field:Schema(example = "https://example.com/player.jpg")
    val imageUrl: String? = null
)

@Schema(description = "응원가 응답")
data class CheerSongResponse(
    val id: UUID,
    val createdAt: OffsetDateTime,
    val userId: UUID,
    val playerName: String,
    val team: String,
    val playerPosition: String,
    val backNumber: Int,
    val rating: Int,
    val lyrics: String,
    val imageUrl: String?
) {
    companion object {
        fun from(cheerSong: CheerSong) = CheerSongResponse(
            id = cheerSong.id,
            createdAt = cheerSong.createdAt,
            userId = cheerSong.userId,
            playerName = cheerSong.playerName,
            team = cheerSong.team,
            playerPosition = cheerSong.playerPosition,
            backNumber = cheerSong.backNumber,
            rating = cheerSong.rating,
            lyrics = cheerSong.lyrics,
            imageUrl = cheerSong.imageUrl
        )
    }
}
