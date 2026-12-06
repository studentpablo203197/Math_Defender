import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class EkranPoziomow {
    public static void pokazMenuPoziomow(){
        Label tytul = new Label("Wybór poziomów");
        tytul.setStyle("-fx-font-size: 28px; -fx-font-weight: bold;");

        HBox poziomy = new HBox(15);
        poziomy.setAlignment(Pos.CENTER);

        for (int i = 1; i <= 5; i++) {
            int nrPoziomu = i;
            Button przyciskPoziomu = new Button("Poziom " + nrPoziomu);
            przyciskPoziomu.setPrefSize(140, 80);
            przyciskPoziomu.setOnAction(e -> EkranGry.pokazEkranGry(nrPoziomu));
            poziomy.getChildren().add(przyciskPoziomu);
        }

        Button przyciskPowrotu = new Button("Powrót do menu");
        przyciskPowrotu.setOnAction(e -> EkranStartowy.pokazMenuStartowe());

        VBox uklad = new VBox(30, tytul, poziomy, przyciskPowrotu);
        uklad.setAlignment(Pos.CENTER);
        uklad.setPadding(new Insets(40));

        Main.ustawScene(uklad);
    }
}