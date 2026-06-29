import javafx.application.Application;
import javafx.geometry.Pos; // Import Position class
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.text.*;
import javafx.scene.paint.Color;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;

public class StudentPerformance extends Application {

    // Database credentials
    private static final String DB_URL = "jdbc:mysql://localhost:3307/db"; // Replace with your database name
    private static final String USER = "root"; // Replace with your MySQL username
    private static final String PASSWORD = "your_password"; // Replace with your MySQL password

    private TextField usernameField;
    private PasswordField passwordField;
    private String loggedInUserRole;
    private String studentRollNumber;

    @Override
    public void start(Stage primaryStage) {
        // Initialize login UI
        VBox loginLayout = createLoginLayout(primaryStage);
        loginLayout.setAlignment(Pos.CENTER);
        Scene loginScene = new Scene(loginLayout, 800, 700);

        primaryStage.setTitle("Student Performance Report Login");
        primaryStage.setScene(loginScene);
        primaryStage.show();
    }

    // Method to create the login layout
    private VBox createLoginLayout(Stage primaryStage) {
        Label titleLabel = new Label("User Login");
		titleLabel.setFont(Font.font("Algerian",50));
		titleLabel.setStyle("-fx-text-fill:blue;");
		Label usernameLabel = new Label("Username:");
		usernameLabel.setFont(Font.font("Times New Roman",20));
        TextField usernameField = new TextField();
		usernameField.setPrefWidth(70); // Set preferred width to 150 pixels
		usernameField.setPrefHeight(30);
		usernameField.setMaxWidth(150);
		Label passwordLabel = new Label("Password:");
		passwordLabel.setFont(Font.font("Times New Roman",20));
        TextField passwordField = new PasswordField();
		passwordField.setPrefWidth(70); // Set preferred width to 150 pixels
		passwordField.setPrefHeight(30);
		passwordField.setMaxWidth(150);
        Label resultLabel = new Label();
		resultLabel.setFont(Font.font("Times New Roman",20));

        Button studentLoginButton = new Button("Login as Student");
		studentLoginButton.setFont(Font.font("Times New Roman",20));
        Button lecturerLoginButton = new Button("Login as Lecturer");
		lecturerLoginButton.setFont(Font.font("Times New Roman",20));

        studentLoginButton.setOnAction(event -> {
            String username = usernameField.getText();
            String password = passwordField.getText();

            // Check student login validity
            validateStudentLogin(username, password,resultLabel);
        });

        lecturerLoginButton.setOnAction(event -> {
            String username = usernameField.getText();
            String password = passwordField.getText();

            // Check lecturer login validity
            validateLecturerLogin(username, password,resultLabel);
        });

        VBox layout = new VBox(30,titleLabel,usernameLabel , usernameField,passwordLabel
                , passwordField, studentLoginButton, lecturerLoginButton, resultLabel);
   
        return layout;
    }

    // Method to validate student login
    private void validateStudentLogin(String username, String password, Label resultLabel) {
        String query = "SELECT * FROM studentlogin WHERE username = ? AND password = ?"; // Assuming roll number is stored as 'id'
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);

            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                loggedInUserRole = "student";
                studentRollNumber = username; // Assuming roll number is the username
                openPerformanceReportPage();
            } else {
                resultLabel.setText("Invalid student credentials!");
            }

        } catch (Exception e) {
            resultLabel.setText("Exception:"+e.getMessage());
        }
    }

    // Method to validate lecturer login
    private void validateLecturerLogin(String username, String password, Label resultLabel) {
        String query = "SELECT * FROM lecturerlogin WHERE username = ? AND password = ?";
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);

            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                loggedInUserRole = "lecturer";
                openPerformanceReportPage();
            } else {
                resultLabel.setText("Invalid lecturer credentials!");
            }

        } catch (Exception e) {
            resultLabel.setText("Exception:"+e.getMessage());
        }
    }

    // Method to open the performance report page
    private void openPerformanceReportPage()
	{
		Stage reportStage = new Stage();
        VBox reportLayout = createPerformanceReportLayout();
		reportLayout.setAlignment(Pos.CENTER);
        Scene reportScene = new Scene(reportLayout, 800, 700);

        reportStage.setTitle("Student Performance Report");
        reportStage.setScene(reportScene);
		reportStage.show();
    }

    // Method to create the performance report layout
    private VBox createPerformanceReportLayout() {
        Label reportTitle = new Label("Student Performance Report");
		reportTitle.setFont(Font.font("Algerian",30));
		reportTitle.setStyle("-fx-text-fill:Green;");
		Label rollLabel = new Label("Roll Number:");
		rollLabel.setFont(Font.font("Times New Roman",20));
        TextField rollNumberField = new TextField();
		rollNumberField.setPrefWidth(70); // Set preferred width to 150 pixels
		rollNumberField.setPrefHeight(30);
		rollNumberField.setMaxWidth(150);
        Button viewResultButton = new Button("submit");
		viewResultButton.setFont(Font.font("Times New Roman",20));
        Label reportResultLabel = new Label();
		reportResultLabel.setFont(Font.font("Times New Roman",20));

        viewResultButton.setOnAction(event -> {
            String rollNumber;
            if (loggedInUserRole.equals("lecturer")) {
                rollNumber = rollNumberField.getText();
            } else {
                rollNumber = studentRollNumber; // Student can only view their own result
            }

            getStudentPerformance(rollNumber, reportResultLabel); // Pass the label to be updated
        });

        VBox layout = new VBox(30,reportTitle, rollLabel, rollNumberField, viewResultButton, reportResultLabel);

        // Disable roll number input for students
        if (loggedInUserRole.equals("student")) {
            rollNumberField.setDisable(true);
            rollNumberField.setText(studentRollNumber);
        }

        return layout;
    }

    // Get student performance details by roll number and directly update the label
    private void getStudentPerformance(String rollNumber, Label reportResultLabel) {
        String query = "SELECT * FROM studentlist1 WHERE hallnumber = ?";

        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, rollNumber);
            ResultSet rs = preparedStatement.executeQuery();

            if (rs.next()) {
                String name = rs.getString("name");
                int tel = rs.getInt("tel");
                int eng = rs.getInt("eng");
                int mat = rs.getInt("mat");
                int sci = rs.getInt("sci");
                int soc = rs.getInt("soc");
                int hin = rs.getInt("hin");
                String result;
                int total = tel + hin + eng + mat + sci + soc;
                double percentage = (total / 600.0) * 100;
                DecimalFormat df = new DecimalFormat("#.00");
                if (tel < 35 || hin < 20 || eng < 35 || mat < 34 || sci < 35 || soc < 35)
                    result = "Fail";
                else
                    result = "Pass";
                reportResultLabel.setText("Name        :  " + name + "\nTelugu        :  " + tel + "\nHindi          :  " + hin +
                        "\nEnglish       :  " + eng + "\nMaths         :  " + mat + "\nScience       :  " + sci + "\nSocial         :  " + soc +
                        "\nTotal          :  " + total + "\nPercentage :  " + df.format(percentage) + "\nResult        :  " + result);
            } else {
                reportResultLabel.setText("No results found for Roll Number: " + rollNumber);
            }

        } catch (Exception e) {
            reportResultLabel.setText("Error:"+e.getMessage());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
