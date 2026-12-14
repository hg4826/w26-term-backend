package kr.ac.kumoh.s2025112071.w26_term_backend.domain.cheersong.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.OffsetDateTime
import java.util.*

/**
 * 응원가 엔티티 (Supabase 테이블 public.cheer_songs 와 1:1 매핑)
 * - ddl-auto: validate 로 기동 시 테이블 구조와 일치하는지 검증한다.
 * - 컬럼명은 Spring 기본 전략에 따라 camelCase → snake_case 로 자동 변환된다.
 *   (예: playerName → player_name, imageUrl → image_url)
 */
@Entity
@Table(name = "cheer_songs")
class CheerSong(
    // 기본키: UUID (DB 기본값 gen_random_uuid() 와 동일한 형식)
    @Id
    val id: UUID = UUID.randomUUID(),

    // 등록 시각: 목록을 최신순으로 정렬할 때 사용
    val createdAt: OffsetDateTime = OffsetDateTime.now(),

    // 작성자 ID: Supabase Auth 사용자 ID(JWT 의 sub). 사용자별 데이터 분리에 사용
    val userId: UUID,

    // 선수 이름 (검색 대상)
    var playerName: String,

    // 소속 팀 (기본값: 삼성 라이온즈)
    var team: String = "삼성 라이온즈",

    // 포지션: 투수/포수/내야수/외야수 (DB CHECK 제약 + DTO 검증)
    var playerPosition: String,

    // 등번호: 0~999
    var backNumber: Int,

    // 선호도: 1~5 (프론트에서 별점으로 표시)
    var rating: Int,

    // 응원가 가사 (길이 제한 없는 TEXT 타입)
    @Column(columnDefinition = "TEXT")
    var lyrics: String,

    // 선수 프로필 이미지 URL (선택값, 없으면 프론트에서 기본 이미지 출력)
    @Column(columnDefinition = "TEXT")
    var imageUrl: String? = null
)
