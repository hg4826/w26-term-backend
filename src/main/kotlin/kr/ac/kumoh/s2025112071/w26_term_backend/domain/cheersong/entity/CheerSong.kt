package kr.ac.kumoh.s2025112071.w26_term_backend.domain.cheersong.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.OffsetDateTime
import java.util.*

@Entity
@Table(name = "cheer_songs")
class CheerSong(
    @Id
    val id: UUID = UUID.randomUUID(),

    val createdAt: OffsetDateTime = OffsetDateTime.now(),

    val userId: UUID,

    var playerName: String,

    var team: String = "삼성 라이온즈",

    var playerPosition: String,

    var backNumber: Int,

    var rating: Int,

    @Column(columnDefinition = "TEXT")
    var lyrics: String,

    @Column(columnDefinition = "TEXT")
    var imageUrl: String? = null
)
