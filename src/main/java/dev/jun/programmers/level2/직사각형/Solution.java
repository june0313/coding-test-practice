package dev.jun.programmers.level2.직사각형;

/**
 * 문제 설명
 * 직사각형을 만드는 데 필요한 4개의 점 중 3개의 좌표가 주어질 때,
 * 나머지 한 점의 좌표를 구하는 solution 함수를 완성해 주세요.
 * 단, 직사각형의 각 변은 x축, y축에 평행합니다.
 * <p>
 * 입출력 예
 * v                          result
 * [[1, 4], [3, 4], [3, 10]]  [1, 10]
 * [[1, 1], [2, 2], [1, 2]]   [2, 1]
 */
public class Solution {
    public int[] solution(int[][] v) {
        int x1 = v[0][0], x2 = v[1][0], x3 = v[2][0];
        int y1 = v[0][1], y2 = v[1][1], y3 = v[2][1];

        // 3개 중 2개가 같으면, 겹치지 않는 나머지 하나가 답
        int x;
        if (x1 == x2) {
            x = x3;
        } else if (x1 == x3) {
            x = x2;
        } else {
            x = x1;
        }

        int y;
        if (y1 == y2) {
            y = y3;
        } else if (y1 == y3) {
            y = y2;
        } else {
            y = y1;
        }

        return new int[]{x, y};
    }
}
