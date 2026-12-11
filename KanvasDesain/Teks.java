public class Teks extends Bentuk {
    private final String isi;
    private final double ukuranFont;

    public Teks(String nama, double x, double y, String isi, double ukuranFont) {
        super(nama, x, y);
        this.isi = isi;
        this.ukuranFont = ukuranFont;
    }

    // perkiraan kotak teks: lebar huruf = 0,6 x ukuran font
    @Override
    public double hitungLuas() { return isi.length() * 0.6 * ukuranFont * ukuranFont; }
}
