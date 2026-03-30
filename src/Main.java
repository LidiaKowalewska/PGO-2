public static void main(String[] args) {
        Ksiazka K1 = new Ksiazka("Harry_Potter", "JK_Roling", 500, true);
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

    }


