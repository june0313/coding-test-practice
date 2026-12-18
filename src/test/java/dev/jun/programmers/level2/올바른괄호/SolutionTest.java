package dev.jun.programmers.level2.올바른괄호;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SolutionTest {

    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @CsvSource({
            // 올바른 괄호
            "'()', true",
            "'()()', true",
            "'(())()', true",
            "'((()))', true",
            // 올바르지 않은 괄호
            "')(', false",
            "')()(', false",
            "'(()(', false",
            "'())', false",   // 짝 없는 ')' 가 끝에 있음
            "')()', false",   // 짝 없는 ')' 로 시작
            "'())(()', false", // 중간에 닫는 괄호가 먼저 초과
            "')', false",
            "'(', false"
    })
    void solution(String s, boolean expected) {
        assertEquals(expected, new Solution().solution(s));
    }
}
