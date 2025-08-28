package br.com.dio.board.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {
    private static final String URL = "jdbc:h2:mem:boarddb;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void init() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute("CREATE TABLE IF NOT EXISTS board (id IDENTITY PRIMARY KEY, name VARCHAR(255));");
            stmt.execute("CREATE TABLE IF NOT EXISTS column_board (id IDENTITY PRIMARY KEY, name VARCHAR(255), board_id BIGINT);");
            stmt.execute("CREATE TABLE IF NOT EXISTS card (id IDENTITY PRIMARY KEY, title VARCHAR(255), status VARCHAR(50), column_id BIGINT);");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
