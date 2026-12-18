package dev.jun.programmers.sql;

import dev.jun.sql.SqlTestSupport;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class 연도별대장균크기의편차Test extends SqlTestSupport {

    @Test
    void solution() throws Exception {
        QueryResult result = runSolution("연도별대장균크기의편차");

        assertEquals(List.of("YEAR", "YEAR_DEV", "ID"), result.columns());
        assertEquals(List.of(
                List.of("2019", "0", "2"),
                List.of("2019", "133", "1"),
                List.of("2020", "0", "3"),
                List.of("2020", "1000", "6"),
                List.of("2020", "3000", "4"),
                List.of("2021", "0", "5")
        ), result.rows());
    }
}
