-- 연도별 대장균 크기의 편차 구하기 (프로그래머스 SQL)
-- 예시 데이터는 직접 만든 값이다. 문제 페이지의 예시 표로 바꿔 넣어도 된다.

CREATE TABLE ECOLI_DATA (
    ID                   INT          NOT NULL PRIMARY KEY,
    PARENT_ID            INT          NULL,
    SIZE_OF_COLONY       INT          NOT NULL,
    DIFFERENTIATION_DATE DATE         NOT NULL,
    GENOTYPE             INT          NOT NULL
);

INSERT INTO ECOLI_DATA (ID, PARENT_ID, SIZE_OF_COLONY, DIFFERENTIATION_DATE, GENOTYPE) VALUES
    (1, NULL,   17, '2019-01-10',  5),
    (2, NULL,  150, '2019-01-15', 15),
    (3,    1, 4000, '2020-01-16',  7),
    (4,    2, 1000, '2020-02-19',  3),
    (5,    3,   50, '2021-03-03',  9),
    (6,    3, 3000, '2020-05-01', 11);
