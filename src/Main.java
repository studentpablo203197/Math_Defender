import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    public static Stage primaryStage;
    public static DaneUzytkownika[] danePoziomow = new DaneUzytkownika[5];

    static void main(String[] args) {
        launch(args);
    }

    public void start(Stage stage) {
        primaryStage = stage;
        primaryStage.setTitle("Math Defender");
        primaryStage.setResizable(false);
        primaryStage.show();

        for (int i = 0; i < danePoziomow.length; i++){
            danePoziomow[i] = new DaneUzytkownika(i+1);
        }
        EkranStartowy.pokazMenuStartowe();
    }

    public static void ustawScene(Parent root){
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