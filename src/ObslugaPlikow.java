import java.io.File;
import java.util.Locale;
import java.io.FileWriter;
import java.io.IOException;
public class ObslugaPlikow {

    public static String linia = "";
    private static final String NAZWA_PLIKU = "postep_gracza.txt";

    public static void zapiszDoPliku(DaneUzytkownika[] poziomy){
        try {
            FileWriter zapis = new FileWriter(NAZWA_PLIKU);
            for (int i = 0; i < poziomy.length; i++) {
                linia = String.format(
                        Locale.US,
                        "%d,%.2f,%b",
                        poziomy[i].numerPoziomu,
                        poziomy[i].czasUkonczenia,
                        poziomy[i].czyUkonczono);
                zapis.write(linia + "\n");
            }
            zapis.close();
        }catch(IOException e){System.out.println("Wystąpił błąd przy zapisie!!!");}
    }

    public static void usunPlik(){
        File plik = new File(NAZWA_PLIKU);
        if (plik.delete()){System.out.println("Pomyślnie usunięto plik!");}
        else {System.out.println("Wystąpił błąd przy usuwaniu pliku!");}
    }
}


