public class Ksiazka {
    private String tytul;
    private String autor;
    private int liczbaStron;
    private boolean dostepna;

    public Ksiazka(String tytul, String autor, int liczbaStron, boolean dostepna) {
        this.tytul = tytul;
        this.autor = autor;
        this.liczbaStron = liczbaStron;
        this.dostepna = dostepna;
    }

    public String getTytul() {
        return this.tytul;
    }

    public String getAutor(){
        return this.autor;
    }

    public int getLiczbaStron() {
        return this.liczbaStron;
    }
    public boolean getDostepna() {
        return this.dostepna;
    }

    public void wypiszInfo() {
        System.out.println("Tytul: " + this.tytul);
        System.out.println("Autor: " + this.autor);
        System.out.println("LiczbaStron: " + this.liczbaStron);
        System.out.println("Dostepna: " + this.dostepna);
        System.out.println("");
    }
    public boolean wypozycz() {
        if (this.dostepna == true) {
            this.dostepna = false;
           return true;}
        else  {
            return false;}
    }
    public boolean zwroc() {
        if (this.dostepna == false) {
            this.dostepna = true;
            return true;}
        else  {
            return false;}
    }
}