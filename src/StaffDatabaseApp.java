import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import java.sql.*;

public class StaffDatabaseApp extends Application {
    // Database connection
    private final String URL = "jdbc:mysql://localhost:3306/staffdb";
    private final String USER = "root";
    private final String PASSWORD = "";
    private Connection connection;


    private TextField tfId = new TextField();
    private TextField tfLastName = new TextField();
    private TextField tfFirstName = new TextField();
    private TextField tfMi = new TextField();
    private TextField tfAddress = new TextField();
    private TextField tfCity = new TextField();
    private TextField tfState = new TextField();
    private TextField tfTelephone = new TextField();
    private TextField tfEmail = new TextField();
    private Button btView = new Button("View");
    private Button btInsert = new Button("Insert");
    private Button btUpdate = new Button("Update");
    private Label lblStatus = new Label();

    @Override
    public void start(Stage primaryStage) {
        // Connect to database
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            lblStatus.setText("Connected to database");
        } catch (Exception e) {
            lblStatus.setText("Connection failed: " + e.getMessage());
        }

        
        GridPane pane = new GridPane();
        pane.setPadding(new Insets(10));
        pane.setHgap(5);
        pane.setVgap(5);

        // Add labels and text 
        pane.add(new Label("ID"), 0, 0);
        pane.add(tfId, 1, 0);
        pane.add(new Label("Last Name"), 0, 1);
        pane.add(tfLastName, 1, 1);
        pane.add(new Label("First Name"), 0, 2);
        pane.add(tfFirstName, 1, 2);
        pane.add(new Label("MI"), 0, 3);
        pane.add(tfMi, 1, 3);
        pane.add(new Label("Address"), 0, 4);
        pane.add(tfAddress, 1, 4);
        pane.add(new Label("City"), 0, 5);
        pane.add(tfCity, 1, 5);
        pane.add(new Label("State"), 0, 6);
        pane.add(tfState, 1, 6);
        pane.add(new Label("Telephone"), 0, 7);
        pane.add(tfTelephone, 1, 7);
        pane.add(new Label("Email"), 0, 8);
        pane.add(tfEmail, 1, 8);

        // Add buttons
        pane.add(btView, 0, 9);
        pane.add(btInsert, 1, 9);
        pane.add(btUpdate, 2, 9);
        pane.add(lblStatus, 0, 10, 3, 1);

    
        btView.setOnAction(e -> viewRecord());
        btInsert.setOnAction(e -> insertRecord());
        btUpdate.setOnAction(e -> updateRecord());

      
        Scene scene = new Scene(pane, 350, 350);
        primaryStage.setTitle("Staff Database");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void viewRecord() {
        String id = tfId.getText();
        if (id.isEmpty()) {
            lblStatus.setText("enter ID");
            return;
        }

        try {
            PreparedStatement stmt = connection.prepareStatement("SELECT * FROM Staff WHERE id = ?");
            stmt.setString(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                tfLastName.setText(rs.getString("lastName"));
                tfFirstName.setText(rs.getString("firstName"));
                tfMi.setText(rs.getString("mi"));
                tfAddress.setText(rs.getString("address"));
                tfCity.setText(rs.getString("city"));
                tfState.setText(rs.getString("state"));
                tfTelephone.setText(rs.getString("telephone"));
                tfEmail.setText(rs.getString("email"));
                lblStatus.setText("Record found");
            } else {
                lblStatus.setText("No record with ID " + id);
            }
        } catch (SQLException e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }

    private void insertRecord() {
        String id = tfId.getText();
        if (id.isEmpty()) {
            lblStatus.setText("enter ID");
            return;
        }

        try {
            PreparedStatement stmt = connection.prepareStatement(
                "INSERT INTO Staff (id, lastName, firstName, mi, address, city, state, telephone, email) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)");
            stmt.setString(1, id);
            stmt.setString(2, tfLastName.getText());
            stmt.setString(3, tfFirstName.getText());
            stmt.setString(4, tfMi.getText());
            stmt.setString(5, tfAddress.getText());
            stmt.setString(6, tfCity.getText());
            stmt.setString(7, tfState.getText());
            stmt.setString(8, tfTelephone.getText());
            stmt.setString(9, tfEmail.getText());

            stmt.executeUpdate();
            lblStatus.setText("Record inserted");
        } catch (SQLException e) {
            lblStatus.setText("Insert failed: " + e.getMessage());
        }
    }

    private void updateRecord() {
        String id = tfId.getText();
        if (id.isEmpty()) {
            lblStatus.setText("Please enter ID");
            return;
        }

        try {
            PreparedStatement stmt = connection.prepareStatement(
                "UPDATE Staff SET lastName = ?, firstName = ?, mi = ?, address = ?, city = ?, state = ?, " +
                "telephone = ?, email = ? WHERE id = ?");
            stmt.setString(1, tfLastName.getText());
            stmt.setString(2, tfFirstName.getText());
            stmt.setString(3, tfMi.getText());
            stmt.setString(4, tfAddress.getText());
            stmt.setString(5, tfCity.getText());
            stmt.setString(6, tfState.getText());
            stmt.setString(7, tfTelephone.getText());
            stmt.setString(8, tfEmail.getText());
            stmt.setString(9, id);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                lblStatus.setText("Record updated");
            } else {
                lblStatus.setText("No record with ID " + id);
            }
        } catch (SQLException e) {
            lblStatus.setText("Update failed: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}