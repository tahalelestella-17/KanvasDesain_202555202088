public class Persegi extends Bentuk {
    private final double sisi;

    public Persegi(String nama, double x, double y, double sisi) {
        super(nama, x, y);
        this.sisi = sisi;
    }

    @Override
    public double hitungLuas() { return sisi * sisi; }
}
