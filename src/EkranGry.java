import javafx.animation.Animation;
import javafx.animation.AnimationTimer;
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
    private static int a = 1;
    private static int b = 0;
    private static boolean czyUkonczono = false;

    private static long startCzas;
    private static double stopCzas;
    private static AnimationTimer timer;
    private static Label labelTimer;

    public static void pokazEkranGry(int nrPoziomu){
        BorderPane root = new BorderPane();
        labelTimer = new Label("Czas: 0.00");
        labelTimer.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        VBox lewyPanel = new VBox(12,
                new Label("Poziom " + nrPoziomu),
                labelTimer,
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
        przyciskPowrot.setOnAction(e -> koniecPoziomu(nrPoziomu));

        HBox bottomPanel = new HBox(20, new Label("f(x) = "+a+ "x + "+b), przyciskStrzal, przyciskPowrot);
        bottomPanel.setPadding(new Insets(15));
        bottomPanel.setAlignment(Pos.CENTER_RIGHT);
        bottomPanel.setStyle("-fx-background-color: #d9d7d7;");

        root.setLeft(lewyPanel);
        root.setCenter(obszarGry);
        root.setBottom(bottomPanel);

        Main.ustawScene(root);
    }
    public static void startPoziomu(int numer){
        EkranGry.pokazEkranGry(numer);
        timer = null;
        czyUkonczono = true; //ZMIENIĆ PÓŹNIEJ
        startCzas = System.nanoTime();

        timer = new AnimationTimer() {
            @Override
            public void handle(long l) {
                double minelo = (l - startCzas) /1000000000.0;
                labelTimer.setText(String.format("Czas: %.0f",minelo));
            }
        };
        timer.start();
    }

    public static void koniecPoziomu(int numer){
        timer.stop();
        stopCzas = (System.nanoTime() - startCzas) / 1000000000.0;
        if (czyUkonczono){
            Main.danePoziomow[numer-1].zmienDane(stopCzas);
            ObslugaPlikow.zapiszDoPliku(Main.danePoziomow);
            System.out.println("Poziom " + numer + " został zakończony z ukończeniem.");
            System.out.println(Main.danePoziomow[numer-1].numerPoziomu + "\n");
            System.out.println(Main.danePoziomow[numer-1].czasUkonczenia + "\n");
            System.out.println(Main.danePoziomow[numer-1].czyUkonczono + "\n");
        }
        else {
            System.out.println("Poziom " + numer + " został zakończony bez ukończenia.");
        }
        System.out.println("Czas zakończenia: "+ stopCzas);
        czyUkonczono = false;
        EkranPoziomow.pokazMenuPoziomow();
    }
}