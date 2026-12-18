package dev.jun.programmers.level1.직사각형;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class SolutionTest {
    private final Solution solution = new Solution();

    @Test
    void example1() {
        assertArrayEquals(new int[]{1, 10}, solution.solution(new int[][]{{1, 4}, {3, 4}, {3, 10}}));
    }

    @Test
    void example2() {
        assertArrayEquals(new int[]{2, 1}, solution.solution(new int[][]{{1, 1}, {2, 2}, {1, 2}}));
    }

    @Test
    void 겹치지_않는_좌표가_세번째에_있는_경우() {
        assertArrayEquals(new int[]{5, 7}, solution.solution(new int[][]{{1, 3}, {1, 7}, {5, 3}}));
    }

    @Test
    void 음수_좌표() {
        assertArrayEquals(new int[]{-2, 4}, solution.solution(new int[][]{{-2, -1}, {3, -1}, {3, 4}}));
    }

    @Test
    void 큰_좌표() {
        int max = 1_000_000_000;
        assertArrayEquals(new int[]{max, max}, solution.solution(new int[][]{{1, 1}, {max, 1}, {1, max}}));
    }

    @Test
    void 정사각형() {
        assertArrayEquals(new int[]{0, 0}, solution.solution(new int[][]{{0, 5}, {5, 5}, {5, 0}}));
    }

    /**
     * 한 직사각형에서 어떤 꼭짓점을 빼든(4가지), 남은 3점이 어떤 순서로 주어지든(6가지)
     * 빠진 꼭짓점을 찾아야 한다. → 24가지 경우 모두 검증
     */
    @TestFactory
    List<DynamicTest> 모든_빠진_꼭짓점과_입력_순서() {
        int[][] corners = {{2, 3}, {7, 3}, {7, 9}, {2, 9}};
        int[][] orders = {{0, 1, 2}, {0, 2, 1}, {1, 0, 2}, {1, 2, 0}, {2, 0, 1}, {2, 1, 0}};

        List<DynamicTest> tests = new ArrayList<>();
        for (int missing = 0; missing < 4; missing++) {
            int[][] rest = new int[3][];
            for (int i = 0, j = 0; i < 4; i++) {
                if (i != missing) rest[j++] = corners[i];
            }

            int[] expected = corners[missing];
            for (int[] order : orders) {
                int[][] v = {rest[order[0]], rest[order[1]], rest[order[2]]};
                String name = Arrays.deepToString(v) + " -> " + Arrays.toString(expected);
                tests.add(DynamicTest.dynamicTest(name,
                        () -> assertArrayEquals(expected, solution.solution(v))));
            }
        }
        return tests;
    }
}
