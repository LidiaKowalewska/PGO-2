public class Biblioteka {
    private Ksiazka[] ksiazki;
    private int liczbaKsiazek;

    public Biblioteka(int pojemnosc) {
        this.liczbaKsiazek = pojemnosc;
        this.ksiazki = new Ksiazka[pojemnosc];
    }

    public void dodajKsiazka(Ksiazka ksiazka) {
        for (int i = 0; i < this.liczbaKsiazek; i++) {
            if (this.ksiazki[i] == null) {
                this.ksiazki[i] = ksiazka;
                System.out.println("Dodano ksiazke numer: " + i + " " + ksiazka.getTytul());
                return;
            }
            System.out.println("Brak miejsca na nowa ksiazke");
        }
    }

        public void WypiszDostepneKsiazki () {
            for (int i = 0; i < this.liczbaKsiazek; i++) {
                if (this.ksiazki[i] != null) {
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
        }


        public int policzDostepneKsiazki () {
        int ile = 0;
        for (int i = 0; i < this.liczbaKsiazek; i++) {
            if (this.ksiazki[i] != null) {
                ile = ile + 1;
            }
            return ile;
        }
    }
}