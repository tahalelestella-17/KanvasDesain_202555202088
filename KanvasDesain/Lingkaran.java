public class Lingkaran extends Bentuk {
    private final double radius;

    public Lingkaran(String nama, double x, double y, double radius) {
        super(nama, x, y);
        this.radius = radius;
    }

    @Override
    public double hitungLuas() { return Math.PI * radius * radius; }
}
