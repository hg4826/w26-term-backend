package kr.ac.kumoh.s2025112071.w26_term_backend.domain.cheersong.service

import kr.ac.kumoh.s2025112071.w26_term_backend.domain.cheersong.dto.CheerSongResponse
import kr.ac.kumoh.s2025112071.w26_term_backend.domain.cheersong.dto.CreateCheerSongRequest
import kr.ac.kumoh.s2025112071.w26_term_backend.domain.cheersong.dto.UpdateCheerSongRequest
import kr.ac.kumoh.s2025112071.w26_term_backend.domain.cheersong.repository.CheerSongRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.*

@Service
@Transactional(readOnly = true)
class CheerSongService(
    private val cheerSongRepository: CheerSongRepository
) {
    @Transactional
    fun createCheerSong(userId: UUID, request: CreateCheerSongRequest): CheerSongResponse {
        val saved = cheerSongRepository.save(request.toEntity(userId))
        return CheerSongResponse.from(saved)
    }

    fun getCheerSong(userId: UUID, id: UUID): CheerSongResponse {
        val cheerSong = cheerSongRepository.findByIdAndUserId(id, userId)
            ?: throw NoSuchElementException("해당 ID의 응원가를 찾을 수 없습니다: $id")
        return CheerSongResponse.from(cheerSong)
    }

    fun getAllCheerSongs(userId: UUID): List<CheerSongResponse> =
        cheerSongRepository.findAllByUserId(userId).map(CheerSongResponse::from)

    fun searchByPlayerName(userId: UUID, keyword: String): List<CheerSongResponse> =
        cheerSongRepository.findAllByUserIdAndPlayerName(userId, keyword).map(CheerSongResponse::from)

    @Transactional
    fun updateCheerSong(userId: UUID, id: UUID, request: UpdateCheerSongRequest): CheerSongResponse {
        val existing = cheerSongRepository.findByIdAndUserId(id, userId)
            ?: throw NoSuchElementException("해당 ID의 응원가를 찾을 수 없습니다: $id")

        existing.playerName = request.playerName
        existing.team = request.team
        existing.playerPosition = request.playerPosition
        existing.backNumber = request.backNumber
        existing.rating = request.rating
        existing.lyrics = request.lyrics
        existing.imageUrl = request.imageUrl?.ifBlank { null }

        return CheerSongResponse.from(cheerSongRepository.save(existing))
    }

    @Transactional
    fun deleteCheerSong(userId: UUID, id: UUID) {
        if (!cheerSongRepository.deleteByIdAndUserId(id, userId)) {
            throw NoSuchElementException("삭제할 응원가를 찾을 수 없습니다: $id")
        }
    }
}
