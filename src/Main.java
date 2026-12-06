import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    public static Stage primaryStage;

    static void main(String[] args) {
        launch(args);
    }

    public void start(Stage stage) {
        primaryStage = stage;
        primaryStage.setTitle("Math Defender");
        primaryStage.setResizable(false);
        EkranStartowy.pokazMenuStartowe();
        primaryStage.show();
    }

    public static void ustawScene(Parent root){
        int a;
        if (primaryStage.getScene() == null) {
            primaryStage.setScene(new Scene(root, 1280, 720));
        } else {
            primaryStage.getScene().setRoot(root);
        }
    }

    public static void closeApp(){
        Platform.exit();
    }
}