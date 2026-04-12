public static void main(String[] args) {

    Biblioteka bibl = new Biblioteka(5);
    bibl.dodajKsiazka(new Ksiazka("Harry_Potter", "JK_Roling", 500, true));
    bibl.dodajKsiazka(new Ksiazka("Bridgertonowie", "Julia_Quinn", 500, true));
    bibl.dodajKsiazka(new Ksiazka("Rok_1984", "George Orwell", 300, true));
    bibl.dodajKsiazka(new Ksiazka("Wesele", "Stanisław Wyspiański", 400, true));
    bibl.dodajKsiazka(new Ksiazka("Zbrodnia i Kara", "Fiodor Dostojewski", 200, true));
    bibl.dodajKsiazka(new Ksiazka("Gra o tron", "George PP Martin", 500, true));

    bibl.policzDostepneKsiazki();
    bibl.WypiszDostepneKsiazki();

    Czytelnik C1 = new Czytelnik("Lidia", "Kowalewska", 128, 4);
    Czytelnik C2 = new Czytelnik("Pawel", "Kowalewski", 345, 0);

    bibl.wypozyczKsiazke("Rok_1984", C1);
    bibl.wypozyczKsiazke("Wesele", C1);

    bibl.wypozyczKsiazke("Zbrodnia i Kara", C2);
    bibl.wypozyczKsiazke("Harry_Potter", C2);

    bibl.WypiszDostepneKsiazki();

    bibl.zwrocKsiazke("Zbrodnia i Kara", C2);
    bibl.zwrocKsiazke("Rok_1984", C1);

    //bibl.WypiszDostepneKsiazki();
}







    //zwrocKsiazke

    //dodanieksiazek, wypisanie dostepnyc ponowne wypusanie zwrot




    /*Ksiazka K1 = new Ksiazka("Harry_Potter", "JK_Roling", 500, true);
    Ksiazka K2 = new Ksiazka("Bridgertonowie", "Julia_Quinn", 500, true);
    Ksiazka K3 = new Ksiazka("Rok_1984", "George Orwell", 300, true);

        System.out.println("Ksiazki w bibliotece do wypozyczenia");
        K1.wypiszInfo();
        K2.wypiszInfo();
        K3.wypiszInfo();

        K1.wypozycz();
        K2.wypozycz();
        K3.wypozycz();

        System.out.println("Wypozyczono ksiazki");

        K1.wypiszInfo();
        K2.wypiszInfo();
        K3.wypiszInfo();

        K1.zwroc();
        K2.zwroc();
        K3.zwroc();

    System.out.println("zwroc ksiazki");
    K1.wypiszInfo();
        K2.wypiszInfo();
        K3.wypiszInfo();




    Czytelnik C1 = new Czytelnik("Lidia", "Kowalewska", 128, 4);
    Czytelnik C2 = new Czytelnik("Pawel", "Kowalewski", 345, 0);

    System.out.println("Lista Czytelnikow");
    C1.WypiszDane();
    C2.WypiszDane();

    C1.zwiekszLiczbaWypozyczen();
    C2.zwiekszLiczbaWypozyczen();
    C2.zwiekszLiczbaWypozyczen();

    System.out.println("Liczba Wypozyczen");
    C1.WypiszDane();
    C2.WypiszDane();

    C1.zmniejszLiczbeWypozyczen();
    C2.zmniejszLiczbeWypozyczen();

    System.out.println("Liczba Zwrotow");
    C1.WypiszDane();
    C2.WypiszDane();

     */
