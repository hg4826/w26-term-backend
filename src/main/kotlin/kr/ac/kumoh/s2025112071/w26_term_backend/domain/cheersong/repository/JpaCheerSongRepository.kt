package kr.ac.kumoh.s2025112071.w26_term_backend.domain.cheersong.repository

import kr.ac.kumoh.s2025112071.w26_term_backend.domain.cheersong.entity.CheerSong
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.*

/**
 * Spring Data JPA 리포지토리
 * - 메서드 이름 규칙(Query Method)으로 JPQL 이 자동 생성된다.
 *   findByIdAndUserId → WHERE id = ? AND user_id = ?
 *   ...PlayerNameContaining... → player_name LIKE %keyword%
 *   ...OrderByCreatedAtDesc → ORDER BY created_at DESC
 */
interface SpringDataCheerSongRepository : JpaRepository<CheerSong, UUID> {
    fun findByIdAndUserId(id: UUID, userId: UUID): CheerSong?
    fun findAllByUserIdOrderByCreatedAtDesc(userId: UUID): List<CheerSong>
    fun findAllByUserIdAndPlayerNameContainingOrderByCreatedAtDesc(userId: UUID, keyword: String): List<CheerSong>
    // 삭제된 행 수를 반환 (0 이면 내 데이터가 아니거나 존재하지 않음)
    fun deleteByIdAndUserId(id: UUID, userId: UUID): Long
}

/**
 * CheerSongRepository 구현체 (어댑터)
 * - 서비스는 Spring Data 인터페이스를 직접 알지 못하고 이 어댑터를 통해 접근한다.
 */
@Repository
class JpaCheerSongRepository(
    private val jpaRepository: SpringDataCheerSongRepository
) : CheerSongRepository {

    override fun save(cheerSong: CheerSong): CheerSong =
        jpaRepository.save(cheerSong)

    override fun findByIdAndUserId(id: UUID, userId: UUID): CheerSong? =
        jpaRepository.findByIdAndUserId(id, userId)

    override fun findAllByUserId(userId: UUID): List<CheerSong> =
        jpaRepository.findAllByUserIdOrderByCreatedAtDesc(userId)

    override fun findAllByUserIdAndPlayerName(userId: UUID, keyword: String): List<CheerSong> =
        jpaRepository.findAllByUserIdAndPlayerNameContainingOrderByCreatedAtDesc(userId, keyword)

    // 1건 이상 삭제되었으면 true
    override fun deleteByIdAndUserId(id: UUID, userId: UUID): Boolean =
        jpaRepository.deleteByIdAndUserId(id, userId) > 0
}
