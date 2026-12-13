package kr.ac.kumoh.s2025112071.w26_term_backend.domain.cheersong.repository

import kr.ac.kumoh.s2025112071.w26_term_backend.domain.cheersong.entity.CheerSong
import java.util.*

interface CheerSongRepository {
    fun save(cheerSong: CheerSong): CheerSong
    fun findByIdAndUserId(id: UUID, userId: UUID): CheerSong?
    fun findAllByUserId(userId: UUID): List<CheerSong>
    fun findAllByUserIdAndPlayerName(userId: UUID, keyword: String): List<CheerSong>
    fun deleteByIdAndUserId(id: UUID, userId: UUID): Boolean
}
