package kr.ac.kumoh.s2025112071.w26_term_backend

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

/**
 * 응원가 관리 백엔드(Spring Boot) 진입점
 * - 강의 템플릿(w26w14-backend)을 기반으로 패키지명·프로젝트명을 본인 학번 기준으로 변경
 */
@SpringBootApplication
class W26TermBackendApplication

// 내장 Tomcat 서버를 띄우고 스프링 컨텍스트를 초기화한다.
fun main(args: Array<String>) {
	runApplication<W26TermBackendApplication>(*args)
}
