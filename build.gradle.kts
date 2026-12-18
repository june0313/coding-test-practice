plugins {
    id("java")
}

group = "dev.jun"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    // SQL 문제 풀이 검증용: 실제 MySQL 8 컨테이너에서 쿼리 실행
    testImplementation(platform("org.testcontainers:testcontainers-bom:2.0.5"))
    testImplementation("org.testcontainers:testcontainers-mysql")
    testRuntimeOnly("com.mysql:mysql-connector-j:26.10.0")
}

tasks.test {
    useJUnitPlatform()
    // 테스트의 System.out 출력(SQL 결과 표 등)을 터미널에 보여준다
    testLogging {
        showStandardStreams = true
    }
}