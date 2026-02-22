# spring-study

Spring Framework 4.2.3 기반 레거시를 Spring Boot로 점진 전환하기 위한 스터디 프로젝트.

## Branch ↔ MD 매핑
아래 표는 각 브랜치의 목적과 스터디 결과 문서(MD)를 매핑한다. 브랜치 작업 완료 후
해당 MD 파일만 `main`에 머지한다.

| Branch | MD File | Topic |
| --- | --- | --- |
| `01-baseline` | `docs/01-baseline.md` | 현재 레거시 기준선 정리 |
| `02-build-gradle` | `docs/02-build-gradle.md` | 빌드 의존성/플러그인 전환 실험 |
| `03-boot-embed` | `docs/03-boot-embed.md` | Spring Boot 도입 및 내장 서버 전환 |
| `04-boot-config` | `docs/04-boot-config.md` | 설정 구조/프로파일 정리 |
| `05-test` | `docs/05-test.md` | 테스트 구성(JUnit/Mockito 등) 전환 |

## MD 작성 규칙
- 각 브랜치 작업은 결과를 `docs/*.md`로 정리한다.
- `main`에는 결과 MD만 머지한다.
- 브랜치명과 MD 파일 매핑은 이 README에 유지한다.
