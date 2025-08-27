# 🚀 springboot3.4-template-jdk21

📌 `JDK 21` 기반, `Spring Boot 3.4.x`를 사용한 **웹 애플리케이션 템플릿 프로젝트**

---

## ✅ 주요 구성
- Spring Boot : `3.4.x`
- Build Tool : Maven (`jar` packaging)
- Lombok : 보일러플레이트 코드 제거용
- Swagger (springdoc-openapi) : API 문서 자동화
- H2 Database (in-memory, 예제용)
- 기본 계층 구조 : Controller / Service / Repository

---

## 🧱 구성 요소 (예시 포함)

| 구성                            | 설명 |
|-------------------------------|------|
| `APIController.java`          | `/hello` GET 엔드포인트 예제 |
| `APIService.java`           | 비즈니스 로직 예제 |
| `APIRepository.java`        | H2 DB 연동 예제 |
| `application.yml`             | 환경 설정 파일 (port, DB 등) |
| `OpenApiConfig.java`          | Swagger(OpenAPI 3) 기본 설정 |
| `GlobalExceptionHandler.java` | 예외 처리용 `@RestControllerAdvice` 샘플 |

---

## 📦 Swagger (springdoc-openapi)

- **엔드포인트**
  ```
  http://localhost:8080/swagger-ui/index.html
  ```

- `springdoc-openapi-starter-webmvc-ui` 의존성 포함  
  → Controller에 선언된 `@RestController`, `@RequestMapping` 기반으로 API 문서 자동 생성

---

## 🧾 로그 설정 (Logback)

- Spring Boot 기본 로깅인 **Logback** 사용
- 로그 레벨: `INFO`
- `application.yml`에서 조정 가능
- 파일 기반 로그 설정도 확장 가능

---

## 🛠️ 환경

- Java 21
- Spring Boot 3.4.x
- IDE : IntelliJ IDEA, VS Code, Eclipse (추천: IntelliJ)

---

## 📁 디렉토리 구조 (요약)

```
src/
├── main/
│   ├── java/
│   │   └── com/d0iloppa/springboot3/template/
│   │       ├── config/                 # Swagger, App Config
│   │       ├── controller/             # REST Controller
│   │       ├── repository/             # Repository (JPA/H2 예제)
│   │       ├── service/                # Service 계층
│   │       ├── util/                   # 공용 유틸 클래스
│   │       └── BackendApplication.java # Spring Boot 실행 진입점
│   └── resources/
│       ├── application.yml    # 설정
│       └── static/            # 정적 리소스
└── test/
    └── java/                  # JUnit5 + Spring Boot Test
```

---

## 📦 Dependencies (gradle 주요 부분)

``` gradle
dependencies {
	implementation 'org.springframework.boot:spring-boot-starter-data-jpa'
	implementation 'org.springframework.boot:spring-boot-starter-security'
	implementation 'org.springframework.boot:spring-boot-starter-validation'
	implementation 'org.springframework.boot:spring-boot-starter-web'
	compileOnly 'org.projectlombok:lombok'
	runtimeOnly 'org.postgresql:postgresql'
	annotationProcessor 'org.projectlombok:lombok'
	testImplementation 'org.springframework.boot:spring-boot-starter-test'
	testImplementation 'org.springframework.security:spring-security-test'
	testRuntimeOnly 'org.junit.platform:junit-platform-launcher'

	// Thymeleaf
	implementation 'org.springframework.boot:spring-boot-starter-thymeleaf'

	// Swagger (springdoc-openapi)
	implementation 'org.springdoc:springdoc-openapi-starter-webmvc-ui:2.6.0'

	// --- Gson ---
	implementation 'com.google.code.gson:gson:2.11.0'
}
```

---

## 🚀 시작하기

1. Git Clone
    ```bash
    git clone https://github.com/D0iloppa/springboot3.4-template-jdk21.git
    cd springboot3.4-template-jdk21
    ```

2. 빌드 & 실행
    ```bash
    mvn spring-boot:run
    ```

3. 접속
    ```
    http://localhost:8080/hello
    http://localhost:8080/swagger-ui/index.html
    ```

---

## 🧪 샘플 기능

- `/hello` GET → 단순 문자열 응답
- Swagger UI에서 API 테스트 가능
- Lombok 기반 DTO 예제
- H2 in-memory DB와 Repository 샘플

---
