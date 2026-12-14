package kr.ac.kumoh.s2025112071.w26_term_backend.domain.cheersong.repository

import kr.ac.kumoh.s2025112071.w26_term_backend.domain.cheersong.entity.CheerSong
import java.util.*

/**
 * 응원가 저장소 인터페이스 (서비스 계층이 의존하는 추상화)
 * - 모든 조회/삭제 메서드가 userId 를 함께 받아 "내 데이터"만 다루도록 강제한다.
 * - 실제 구현은 JpaCheerSongRepository (Spring Data JPA 기반)
 */
interface CheerSongRepository {
    fun save(cheerSong: CheerSong): CheerSong
    fun findByIdAndUserId(id: UUID, userId: UUID): CheerSong?
    fun findAllByUserId(userId: UUID): List<CheerSong>
    fun findAllByUserIdAndPlayerName(userId: UUID, keyword: String): List<CheerSong>
    fun deleteByIdAndUserId(id: UUID, userId: UUID): Boolean
}
