public class DaneUzytkownika {
    int numerPoziomu;
    double czasUkonczenia;
    boolean czyUkonczono;

    DaneUzytkownika(int nrPoziomu){
        this.numerPoziomu = nrPoziomu;
        this.czasUkonczenia = 0.0;
        this.czyUkonczono = false;
    }

    public void zmienDane(double czas){
        this.czyUkonczono = true;
        this.czasUkonczenia = czas;
    }


    public static void resetDanych(){
        for (int i = 0; i < Main.danePoziomow.length; i++){
            Main.danePoziomow[i].czasUkonczenia = 0.0;
            Main.danePoziomow[i].czyUkonczono = false;
        }
        ObslugaPlikow.usunPlik();
    }
}
