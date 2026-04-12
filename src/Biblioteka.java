public class Biblioteka {
    private Ksiazka[] ksiazki;
    private int liczbaKsiazek;

    public Biblioteka(int pojemnosc) {
        this.liczbaKsiazek = pojemnosc;
        this.ksiazki = new Ksiazka[pojemnosc];
    }

    public void dodajKsiazka(Ksiazka ksiazka) {
        int dodano = 0;
        for (int i = 0; i < this.liczbaKsiazek; i++) {
            if (this.ksiazki[i] == null) {
                this.ksiazki[i] = ksiazka;
                dodano++;
                System.out.println("Dodano ksiazke " + ksiazka.getTytul());
                break;
            }
        }
        if (dodano == 0)
            System.out.println("Brak miejsca na nowa ksiazke");
    }

        public void WypiszDostepneKsiazki () {
        System.out.println("Dostepne ksiazki w bibliotece");
            for (int i = 0; i < this.liczbaKsiazek; i++) {
                if (this.ksiazki[i] != null && this.ksiazki[i].getDostepna()) {
                    this.ksiazki[i].wypiszInfo();
                }
            }
        }


        public Ksiazka znajdzKsiazkePoTytule (String tytul){
            for (int i = 0; i < this.liczbaKsiazek; i++) {
                if (this.ksiazki[i] != null) {
                    if (this.ksiazki[i].getTytul().equals(tytul)) {
                        return this.ksiazki[i];
                    }
                }
            }
            return null;
        }


        public int policzDostepneKsiazki () {
        int ile = 0;
        for (int i = 0; i < this.liczbaKsiazek; i++) {
            if (this.ksiazki[i] != null) {
                ile = ile + 1;
            }
        }
        System.out.println("Liczba dostępnych książek: " + ile);
        return ile;
    }

    public void wypozyczKsiazke(String tytul, Czytelnik czytelnik)
    {

        Ksiazka K;
        K = this.znajdzKsiazkePoTytule(tytul);
        if (K != null) {
            if (K.getDostepna()) {
                K.wypozycz();
                czytelnik.zwiekszLiczbaWypozyczen();
                System.out.println("Czytelnik: " + czytelnik.GetImie() + " wypozyczyl ksiazke: " + tytul);
            }
            else
                System.out.println("Ksiazka jest juz wypozyczona");
        }
        else
            System.out.println("Nie znaleziono ksiazki o Tytule " + tytul);
    }

    public  void zwrocKsiazke(String tytul, Czytelnik czytelnik)
    {
        Ksiazka K;
        K = this.znajdzKsiazkePoTytule(tytul);
        if (K != null) {
            if (!K.getDostepna()) {
                K.zwroc();
                czytelnik.zmniejszLiczbeWypozyczen();
                System.out.println("Czytelnik: " + czytelnik.GetImie() + " zwrocil ksiazke: " + tytul);

            }
           else
               System.out.println("Ksiazka jest juz zwrocona");
        }
        else
            System.out.println("Nie znaleziono ksiazki o Tytule " + tytul);
    }
}
