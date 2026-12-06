import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;


public class EkranStartowy {
    public static void pokazMenuStartowe(){
        Label tytul = new Label("Math Defender");
        tytul.setStyle("-fx-font-size: 36px; -fx-font-weight: bold;");

        Button przyciskPoziomy = new Button("Wybór poziomów");
        Button przyciskReset = new Button("Reset progresu");
        Button PrzyciskWyjscie = new Button("Wyjście");

        przyciskPoziomy.setOnAction(e -> EkranPoziomow.pokazMenuPoziomow());
        przyciskReset.setOnAction(e -> System.out.println("Reset progresu *TODO*"));
        PrzyciskWyjscie.setOnAction(e -> Main.closeApp());

        VBox uklad = new VBox(20, tytul, przyciskPoziomy, przyciskReset, PrzyciskWyjscie);
        uklad.setAlignment(Pos.CENTER);
        uklad.setPadding(new Insets(40));

        Main.ustawScene(uklad);
    }
}