package dev.jun.programmers.sql;

import org.testcontainers.mysql.MySQLContainer;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * SQL 문제 테스트 공통 기능.
 * <p>
 * MySQL 8 컨테이너 하나를 모든 SQL 테스트가 함께 쓴다 (JVM 종료 시 자동 정리).
 * 문제마다 src/test/resources/sql/{문제이름}/ 아래에
 * - schema.sql   : 테이블 생성 + 예시 데이터
 * - solution.sql : 내 풀이 쿼리 (SELECT 한 개)
 * 를 두고, {@link #runSolution(String)} 으로 실행 결과를 받아 검증한다.
 */
public abstract class SqlTestSupport {

    private static final MySQLContainer MYSQL = new MySQLContainer("mysql:8.0")
            .withCommand("--character-set-server=utf8mb4", "--collation-server=utf8mb4_unicode_ci");

    static {
        MYSQL.start();
    }

    /** 쿼리 실행 결과: 컬럼 이름 목록 + 각 행의 값(문자열, NULL 은 null) */
    public record QueryResult(List<String> columns, List<List<String>> rows) {
    }

    /**
     * 빈 데이터베이스에 schema.sql 을 적용한 뒤 solution.sql 을 실행한다.
     *
     * @param problem src/test/resources/sql/ 아래의 문제 폴더 이름
     */
    protected QueryResult runSolution(String problem) throws SQLException {
        String schema = readResource("sql/" + problem + "/schema.sql");
        String solution = readResource("sql/" + problem + "/solution.sql");

        try (Connection conn = DriverManager.getConnection(
                MYSQL.getJdbcUrl(), "root", MYSQL.getPassword());
             Statement stmt = conn.createStatement()) {

            stmt.execute("DROP DATABASE IF EXISTS practice");
            stmt.execute("CREATE DATABASE practice");
            stmt.execute("USE practice");

            for (String sql : splitStatements(schema)) {
                stmt.execute(sql);
            }

            List<String> queries = splitStatements(solution);
            if (queries.size() != 1) {
                throw new IllegalStateException("solution.sql 에는 쿼리가 하나만 있어야 합니다: " + queries.size() + "개");
            }

            try (ResultSet rs = stmt.executeQuery(queries.get(0))) {
                QueryResult result = toResult(rs);
                System.out.println("[" + problem + "]");
                System.out.println(queries.get(0));
                System.out.println(toTable(result));
                return result;
            }
        }
    }

    /** mysql 클라이언트처럼 결과를 표로 만든다. */
    private static String toTable(QueryResult result) {
        List<String> columns = result.columns();
        int[] widths = new int[columns.size()];
        for (int i = 0; i < columns.size(); i++) {
            widths[i] = displayWidth(columns.get(i));
            for (List<String> row : result.rows()) {
                widths[i] = Math.max(widths[i], displayWidth(cell(row.get(i))));
            }
        }

        StringBuilder border = new StringBuilder("+");
        for (int w : widths) {
            border.append("-".repeat(w + 2)).append('+');
        }

        StringBuilder sb = new StringBuilder();
        sb.append(border).append('\n');
        appendRow(sb, columns, widths);
        sb.append(border).append('\n');
        for (List<String> row : result.rows()) {
            appendRow(sb, row, widths);
        }
        sb.append(border).append('\n');
        sb.append(result.rows().size()).append(" rows");
        return sb.toString();
    }

    private static void appendRow(StringBuilder sb, List<String> values, int[] widths) {
        sb.append('|');
        for (int i = 0; i < widths.length; i++) {
            String value = cell(values.get(i));
            sb.append(' ').append(value)
                    .append(" ".repeat(widths[i] - displayWidth(value)))
                    .append(" |");
        }
        sb.append('\n');
    }

    private static String cell(String value) {
        return value == null ? "NULL" : value;
    }

    /** 한글 등 전각 문자는 터미널에서 2칸을 차지하므로 2로 센다. */
    private static int displayWidth(String s) {
        int width = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            boolean wide = (c >= 0x1100 && c <= 0x115F) || (c >= 0x2E80 && c <= 0xA4CF)
                    || (c >= 0xAC00 && c <= 0xD7A3) || (c >= 0xF900 && c <= 0xFAFF)
                    || (c >= 0xFF00 && c <= 0xFF60) || (c >= 0xFFE0 && c <= 0xFFE6);
            width += wide ? 2 : 1;
        }
        return width;
    }

    private static QueryResult toResult(ResultSet rs) throws SQLException {
        ResultSetMetaData meta = rs.getMetaData();
        int count = meta.getColumnCount();

        List<String> columns = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            columns.add(meta.getColumnLabel(i));
        }

        List<List<String>> rows = new ArrayList<>();
        while (rs.next()) {
            List<String> row = new ArrayList<>();
            for (int i = 1; i <= count; i++) {
                row.add(rs.getString(i));
            }
            rows.add(row);
        }
        return new QueryResult(columns, rows);
    }

    /** ';' 기준으로 문장을 나눈다. '--' 주석 줄은 제거한다. (문자열 안의 ';' 는 쓰지 않는다고 가정) */
    private static List<String> splitStatements(String script) {
        StringBuilder withoutComments = new StringBuilder();
        for (String line : script.split("\n")) {
            if (!line.strip().startsWith("--")) {
                withoutComments.append(line).append('\n');
            }
        }

        List<String> statements = new ArrayList<>();
        for (String part : withoutComments.toString().split(";")) {
            if (!part.isBlank()) {
                statements.add(part.strip());
            }
        }
        return statements;
    }

    private static String readResource(String path) {
        try (InputStream in = SqlTestSupport.class.getClassLoader().getResourceAsStream(path)) {
            if (in == null) {
                throw new IllegalArgumentException("리소스를 찾을 수 없습니다: " + path);
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }
}
