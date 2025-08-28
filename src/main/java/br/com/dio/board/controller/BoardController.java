package br.com.dio.board.controller;

import br.com.dio.board.model.Board;
import br.com.dio.board.repository.Database;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextInputDialog;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BoardController {

    @FXML
    private ListView<String> boardList;

    @FXML
    public void initialize() {
        Database.init();
        loadBoards();
    }

    @FXML
    public void onCreateBoard() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Novo Board");
        dialog.setHeaderText("Criar um novo Board");
        dialog.setContentText("Nome:");

        dialog.showAndWait().ifPresent(name -> {
            try (Connection conn = Database.getConnection();
                 PreparedStatement ps = conn.prepareStatement("INSERT INTO board (name) VALUES (?)")) {
                ps.setString(1, name);
                ps.executeUpdate();
                loadBoards();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        });
    }

    private void loadBoards() {
        boardList.getItems().clear();
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM board");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                boardList.getItems().add(rs.getString("name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
