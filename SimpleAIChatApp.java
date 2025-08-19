import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class SimpleAIChatApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        Label titleLabel = new Label("Ask AI Anything");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-text-fill: darkblue;");

        TextField inputField = new TextField();
        inputField.setPromptText("Type your question here...");

        Button askButton = new Button("Ask");
        TextArea responseArea = new TextArea();
        responseArea.setEditable(false);
        responseArea.setWrapText(true);

        askButton.setOnAction(e -> {
            String question = inputField.getText();
            if (!question.trim().isEmpty()) {
                String answer = getSimulatedAIResponse(question);
                responseArea.setText("You: " + question + "\n\nAI: " + answer);
            }
        });

        VBox layout = new VBox(10, titleLabel, inputField, askButton, responseArea);
        layout.setPadding(new Insets(20));
        layout.setStyle("-fx-background-color: #f0f8ff;");

        Scene scene = new Scene(layout, 500, 400);
        primaryStage.setTitle("JavaFX AI Chat");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Simulated AI response logic
    private String getSimulatedAIResponse(String prompt) {
        prompt = prompt.toLowerCase();
        if (prompt.contains("hello")) {
            return "Hi there! How can I help you today?";
        } else if (prompt.contains("weather")) {
            return "I'm not connected to the internet, but it's always sunny in code!";
        } else if (prompt.contains("your name")) {
            return "I'm your friendly AI assistant, built with JavaFX.";
        } else {
            return "That's an interesting question! Let's explore it together.";
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
