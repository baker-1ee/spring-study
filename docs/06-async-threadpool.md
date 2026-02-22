# Async ThreadPool (Spring Framework 4.2.3)

Spring Framework 4.2.3 환경에서 `@Async`를 사용할 수 있도록 ThreadPoolTaskExecutor 기반의 설정을 추가했다.

## 구성 요소
- `@EnableAsync`로 비동기 실행 활성화
- `ThreadPoolTaskExecutor`를 `appTaskExecutor` 빈으로 등록
- `AsyncConfigurer`를 통해 기본 Executor 지정

## 설정 클래스
- `config.baker.lee.AsyncThreadPoolConfig`

## 사용 예시
```java
@Service
public class ReportService {

    @Async("appTaskExecutor")
    public void generateAsync() {
        // background task
    }
}
```

## 참고
- `spring-aop`가 필요하다. (`@Async`는 프록시 기반)
- 코어/맥스 풀 사이즈와 큐 용량은 서비스 특성에 맞게 조정한다.
