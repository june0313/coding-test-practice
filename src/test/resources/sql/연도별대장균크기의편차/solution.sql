-- 연도별 대장균 크기의 편차 구하기
-- 분화된 연도(YEAR)별로, 그 해 가장 큰 대장균 크기 - 각 대장균 크기 = 편차(YEAR_DEV)
-- 출력: YEAR, YEAR_DEV, ID / 정렬: YEAR 오름차순, YEAR_DEV 오름차순
--
-- 배운 점
-- * MAX(...) OVER (PARTITION BY ...) : 행 수를 유지한 채 그룹별 집계값을 각 행에 붙인다 (GROUP BY 와 차이)
-- * OVER () 처럼 비워 두면 테이블 전체가 하나의 그룹
-- * ORDER BY 'YEAR_DEV' 처럼 작은따옴표로 감싸면 문자열 상수로 정렬 -> 정렬이 안 된다. 별칭은 따옴표 없이

SELECT
    YEAR(DIFFERENTIATION_DATE) AS YEAR,
    MAX(SIZE_OF_COLONY) OVER (PARTITION BY YEAR(DIFFERENTIATION_DATE)) - SIZE_OF_COLONY AS YEAR_DEV,
    ID
FROM ECOLI_DATA
ORDER BY YEAR, YEAR_DEV;
