import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.control.Button;
import javafx.geometry.Insets;

public class EkranGry {
    static int a = 1;
    static int b = 0;

    public static void pokazEkranGry(int nrPoziomu){
        BorderPane root = new BorderPane();

        VBox lewyPanel = new VBox(12,
                new Label("Poziom " + nrPoziomu),
                new Button("dy/dx"),
                new Button("∫F(x)dx"),
                new Label("Parametr a"),
                new Slider(-5, 5, 1),
                new Label("Parametr b"),
                new Slider(-5, 5, 0),
                new Button("Reset Funkcji")
        );
        lewyPanel.setPadding(new Insets(15));
        lewyPanel.setPrefWidth(220);
        lewyPanel.setStyle("-fx-background-color: #c4bdbc;");

        Pane obszarGry = new Pane();
        obszarGry.setStyle("-fx-background-color: #ffffff;");
        obszarGry.getChildren().add(new Label("Obszar gry (układ współrzędnych, cele, przeszkody)"));

        Button przyciskStrzal = new Button("STRZAŁ");
        przyciskStrzal.setOnAction(e -> System.out.println("Oddano strzał na poziomie " + nrPoziomu));

        Button przyciskPowrot = new Button("Wyjdź z poziomu");
        przyciskPowrot.setOnAction(e -> EkranPoziomow.pokazMenuPoziomow());

        HBox bottomPanel = new HBox(20, new Label("f(x) = "+a+ "x + "+b), przyciskStrzal, przyciskPowrot);
        bottomPanel.setPadding(new Insets(15));
        bottomPanel.setAlignment(Pos.CENTER_RIGHT);
        bottomPanel.setStyle("-fx-background-color: #d9d7d7;");

        root.setLeft(lewyPanel);
        root.setCenter(obszarGry);
        root.setBottom(bottomPanel);

        Main.ustawScene(root);
    }
}