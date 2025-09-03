package application;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class SampleController {

    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;
    @FXML private TextField phoneField;
    @FXML private Label messageLabel;

    @FXML
    private void handleRegister() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String password = passwordField.getText();
        String confirmPassword = confirmPasswordField.getText();
        String phone = phoneField.getText().trim();

        StringBuilder errors = new StringBuilder();

        if (name.isEmpty()) {
            errors.append("Name is required.\n");
        }
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            errors.append("Invalid email format.\n");
        }
        if (password.length() < 6) {
            errors.append("Password must be at least 6 characters.\n");
        }
        if (!password.equals(confirmPassword)) {
            errors.append("Passwords do not match.\n");
        }
        if (!phone.matches("\\d{10}")) {
            errors.append("Phone number must be 10 digits.\n");
        }

        if (errors.length() > 0) {
            messageLabel.setStyle("-fx-text-fill: red;");
            messageLabel.setText(errors.toString());
        } else {
            messageLabel.setStyle("-fx-text-fill: green;");
            messageLabel.setText("Registration Successful!");
        }
    }
}

