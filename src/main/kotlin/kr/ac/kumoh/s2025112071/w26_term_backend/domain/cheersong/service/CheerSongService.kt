package kr.ac.kumoh.s2025112071.w26_term_backend.domain.cheersong.service

import kr.ac.kumoh.s2025112071.w26_term_backend.domain.cheersong.dto.CheerSongResponse
import kr.ac.kumoh.s2025112071.w26_term_backend.domain.cheersong.dto.CreateCheerSongRequest
import kr.ac.kumoh.s2025112071.w26_term_backend.domain.cheersong.dto.UpdateCheerSongRequest
import kr.ac.kumoh.s2025112071.w26_term_backend.domain.cheersong.repository.CheerSongRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.*

/**
 * 응원가 비즈니스 로직
 * - 클래스 기본은 읽기 전용 트랜잭션, 쓰기 메서드만 @Transactional 로 덮어쓴다.
 * - 모든 메서드는 userId(JWT sub)를 받아 다른 사용자의 데이터에 접근할 수 없다.
 */
@Service
@Transactional(readOnly = true)
class CheerSongService(
    private val cheerSongRepository: CheerSongRepository
) {
    // 등록: DTO → 엔티티 변환 후 저장
    @Transactional
    fun createCheerSong(userId: UUID, request: CreateCheerSongRequest): CheerSongResponse {
        val saved = cheerSongRepository.save(request.toEntity(userId))
        return CheerSongResponse.from(saved)
    }

    // 단건 조회: 내 데이터가 아니면 NoSuchElementException → 404
    fun getCheerSong(userId: UUID, id: UUID): CheerSongResponse {
        val cheerSong = cheerSongRepository.findByIdAndUserId(id, userId)
            ?: throw NoSuchElementException("해당 ID의 응원가를 찾을 수 없습니다: $id")
        return CheerSongResponse.from(cheerSong)
    }

    // 전체 조회: 최신 등록순
    fun getAllCheerSongs(userId: UUID): List<CheerSongResponse> =
        cheerSongRepository.findAllByUserId(userId).map(CheerSongResponse::from)

    // 선수 이름 부분 검색 (예: "영웅" → 김영웅)
    fun searchByPlayerName(userId: UUID, keyword: String): List<CheerSongResponse> =
        cheerSongRepository.findAllByUserIdAndPlayerName(userId, keyword).map(CheerSongResponse::from)

    // 수정: 영속 상태 엔티티의 필드를 변경 (트랜잭션 종료 시 UPDATE)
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

    // 삭제: 삭제된 행이 없으면 404
    @Transactional
    fun deleteCheerSong(userId: UUID, id: UUID) {
        if (!cheerSongRepository.deleteByIdAndUserId(id, userId)) {
            throw NoSuchElementException("삭제할 응원가를 찾을 수 없습니다: $id")
        }
    }
}
