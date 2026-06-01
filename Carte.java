public class Carte {
    private int numarPagini;
    public Carte(int numarPagini) {
        this.numarPagini = numarPagini;

    }
    public boolean equals(Carte carte) {
        return this.numarPagini == carte.numarPagini;
    }
}