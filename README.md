# coding-test-practice

코딩 테스트 대비 알고리즘(Java)과 SQL(MySQL) 문제 풀이 연습 저장소입니다.
프로그래머스, 백준 등 여러 플랫폼의 문제를 풀고, 문제마다 풀이와 테스트를 함께 작성해 엣지 케이스까지 검증합니다.

## 구조

플랫폼별로 패키지를 나눕니다. (예: `dev.jun.programmers`, `dev.jun.baekjoon`)
아래는 프로그래머스 기준 예시입니다.

```
src/main/java/dev/jun/programmers/
  level1/{문제}/Solution.java          # 알고리즘 풀이 (레벨별)
  level2/{문제}/Solution.java
src/test/java/dev/jun/programmers/
  level1/{문제}/SolutionTest.java      # 알고리즘 테스트
  sql/{문제}Test.java                  # SQL 테스트
src/test/java/dev/jun/sql/
  SqlTestSupport.java                  # SQL 테스트 공통, 모든 플랫폼에서 사용 (MySQL 컨테이너 실행 + 결과 출력)
src/test/resources/sql/{문제}/
  schema.sql                           # 테이블 생성 + 예시 데이터
  solution.sql                         # 풀이 쿼리 + 배운 점 메모
```

## 실행

```bash
./gradlew test                              # 전체 테스트
./gradlew test --tests '*올바른괄호*'          # 특정 문제만
```

- Java 기반이며 테스트는 JUnit 5를 사용합니다.
- SQL 테스트는 [Testcontainers](https://testcontainers.com/)로 **MySQL 8 컨테이너**를 띄워 실행하므로 **Docker가 실행 중**이어야 합니다.
  쿼리 결과는 표 형태로 테스트 출력에 표시됩니다.

## 새 문제 추가

**알고리즘**

1. `src/main/java/dev/jun/{플랫폼}/.../{문제}/Solution.java` 에 풀이 작성 (문제 설명과 출처는 주석으로)
   - 프로그래머스는 `programmers/level{N}/` 처럼 레벨별로 구분
2. 같은 패키지 경로의 `src/test/java/.../SolutionTest.java` 에 입출력 예 + 엣지 케이스 테스트 작성

**SQL**

1. `src/test/resources/sql/{문제}/schema.sql` 에 테이블과 예시 데이터 작성
2. `solution.sql` 에 쿼리 하나 작성
3. `src/test/java/dev/jun/{플랫폼}/sql/{문제}Test.java` 에서 `dev.jun.sql.SqlTestSupport` 를 상속해 결과 검증

```java
class 문제이름Test extends SqlTestSupport {
    @Test
    void solution() throws Exception {
        QueryResult result = runSolution("문제이름");
        assertEquals(List.of("COL1", "COL2"), result.columns());
        assertEquals(List.of(List.of("1", "a")), result.rows());
    }
}
```

## 풀이 목록

| 출처 | 구분 | 문제 | 핵심 |
|---|---|---|---|
| 프로그래머스 | Lv.1 | 나머지 한 점 (직사각형) | 3개 중 겹치지 않는 x, y 좌표 찾기 |
| 프로그래머스 | Lv.2 | 올바른 괄호 | 열린 괄호 개수 카운터, 음수가 되면 즉시 실패 |
| 프로그래머스 | SQL | 연도별 대장균 크기의 편차 구하기 | `MAX() OVER (PARTITION BY ...)` 윈도우 함수 |
