public class Czytelnik {
    private String imie;
    private String nazwisko;
    private int numerKarty;
    private int LiczbaWypozyczen;

            public Czytelnik(String imie, String nazwisko, int numerKarty, int liczbaWypozyczen) {
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.numerKarty = numerKarty;
        this.LiczbaWypozyczen = liczbaWypozyczen;
            }
            public void WypiszDane() {
            System.out.println("Imie: " + this.imie);
            System.out.println("Nazwisko: " + this.nazwisko);
            System.out.println("Numer Karty: " + this.numerKarty);
            System.out.println("Liczba Wypozyczen: " + this.LiczbaWypozyczen);
            System.out.println("");
            }

            public void zwiekszLiczbaWypozyczen() {
            this.LiczbaWypozyczen++;
            }

            public void zmniejszLiczbeWypozyczen() {
            if (LiczbaWypozyczen>0) {
                this.LiczbaWypozyczen--;
            }

            }
}
