package controller;

import database.DBConnection;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import model.Opportunity;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class Dashboard extends Application {

    TableView<Opportunity> table;

    TextField txtTitle, txtCategory, txtLocation, txtDeadline;

    @Override
    public void start(Stage stage) {

        Label lblTitle = new Label("DASHBOARD");
        lblTitle.relocate(250, 10);

        table = new TableView<>();
        table.relocate(20, 50);
        table.setPrefSize(550, 200);

        // Columns
        TableColumn<Opportunity, String> colTitle = new TableColumn<>("Title");
        colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));

        TableColumn<Opportunity, String> colCategory = new TableColumn<>("Category");
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));

        TableColumn<Opportunity, String> colLocation = new TableColumn<>("Location");
        colLocation.setCellValueFactory(new PropertyValueFactory<>("location"));

        TableColumn<Opportunity, String> colDeadline = new TableColumn<>("Deadline");
        colDeadline.setCellValueFactory(new PropertyValueFactory<>("deadline"));

        table.getColumns().addAll(colTitle, colCategory, colLocation, colDeadline);

        // INPUT FIELDS
        txtTitle = new TextField();
        txtTitle.setPromptText("Title");
        txtTitle.relocate(20, 270);

        txtCategory = new TextField();
        txtCategory.setPromptText("Category");
        txtCategory.relocate(150, 270);

        txtLocation = new TextField();
        txtLocation.setPromptText("Location");
        txtLocation.relocate(280, 270);

        txtDeadline = new TextField();
        txtDeadline.setPromptText("Deadline");
        txtDeadline.relocate(410, 270);

        // BUTTONS
        Button btnAdd = new Button("Add");
        btnAdd.relocate(20, 310);

        Button btnDelete = new Button("Delete");
        btnDelete.relocate(80, 310);

        Button btnRefresh = new Button("Refresh");
        btnRefresh.relocate(150, 310);

        // 👉 ADD FUNCTION
        btnAdd.setOnAction(e -> addOpportunity());

        // 👉 DELETE FUNCTION
        btnDelete.setOnAction(e -> deleteOpportunity());

        // 👉 REFRESH FUNCTION
        btnRefresh.setOnAction(e -> {
            table.getItems().clear();
            loadData();
        });

        loadData();

        Pane pane = new Pane();
        pane.getChildren().addAll(lblTitle, table,
                txtTitle, txtCategory, txtLocation, txtDeadline,
                btnAdd, btnDelete, btnRefresh);

        Scene scene = new Scene(pane, 600, 400);
        stage.setScene(scene);
        stage.setTitle("Dashboard");
        stage.show();
    }

    // ✅ LOAD DATA
    public void loadData() {
        try {
            Connection conn = DBConnection.getConnection();
            String query = "SELECT * FROM opportunities";

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                Opportunity op = new Opportunity(
                        rs.getInt("opportunity_id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getString("category"),
                        rs.getString("location"),
                        rs.getString("deadline"),
                        rs.getString("posted_by")
                );

                table.getItems().add(op);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ ADD
    public void addOpportunity() {
        try {
            Connection conn = DBConnection.getConnection();

            String query = "INSERT INTO opportunities(title, description, category, location, deadline, posted_by) VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, txtTitle.getText());
            ps.setString(2, "N/A");
            ps.setString(3, txtCategory.getText());
            ps.setString(4, txtLocation.getText());
            ps.setString(5, txtDeadline.getText());
            ps.setString(6, "Admin");

            ps.executeUpdate();

            table.getItems().clear();
            loadData();

            System.out.println("Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ DELETE
    public void deleteOpportunity() {
        try {
            Opportunity selected = table.getSelectionModel().getSelectedItem();

            if (selected == null) {
                System.out.println("Select a row first!");
                return;
            }

            Connection conn = DBConnection.getConnection();

            String query = "DELETE FROM opportunities WHERE opportunity_id=?";

            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, selected.getOpportunityId());

            ps.executeUpdate();

            table.getItems().remove(selected);

            System.out.println("Deleted Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}