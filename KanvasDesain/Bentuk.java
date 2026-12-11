// Induk semua Leaf: menyimpan posisi (x, y)
public abstract class Bentuk extends Komponen {
    protected double x, y;

    protected Bentuk(String nama, double x, double y) {
        super(nama);
        this.x = x;
        this.y = y;
    }

    @Override
    public void geser(double dx, double dy) {
        x += dx;
        y += dy;
    }

    @Override
    public void tampilkan(String indent) {
        System.out.printf("%s- %s (x=%.0f, y=%.0f) luas=%,.2f px2%n",
                indent, nama, x, y, hitungLuas());
    }
}
