package kr.ac.kumoh.s2025112071.w26_term_backend.domain.cheersong.repository

import kr.ac.kumoh.s2025112071.w26_term_backend.domain.cheersong.entity.CheerSong
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.*

interface SpringDataCheerSongRepository : JpaRepository<CheerSong, UUID> {
    fun findByIdAndUserId(id: UUID, userId: UUID): CheerSong?
    fun findAllByUserIdOrderByCreatedAtDesc(userId: UUID): List<CheerSong>
    fun findAllByUserIdAndPlayerNameContainingOrderByCreatedAtDesc(userId: UUID, keyword: String): List<CheerSong>
    fun deleteByIdAndUserId(id: UUID, userId: UUID): Long
}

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

    override fun deleteByIdAndUserId(id: UUID, userId: UUID): Boolean =
        jpaRepository.deleteByIdAndUserId(id, userId) > 0
}
