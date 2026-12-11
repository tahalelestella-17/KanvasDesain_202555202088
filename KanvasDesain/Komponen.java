// Component: induk dari semua objek di kanvas
public abstract class Komponen {
    protected final String nama;
    protected Grup induk;

    protected Komponen(String nama) {
        this.nama = nama;
    }

    // dua operasi seragam
    public abstract double hitungLuas();
    public abstract void geser(double dx, double dy);

    public abstract void tampilkan(String indent);

    public String getNama() { return nama; }
    public Grup getInduk()  { return induk; }

    // hanya Kanvas yang menolak punya induk
    protected boolean bolehPunyaInduk() { return true; }

    // telusuri ke atas sampai root, O(h)
    public boolean adalahKeturunanDari(Komponen x) {
        for (Grup g = induk; g != null; g = g.induk) {
            if (g == x) return true;
        }
        return false;
    }

    // pemeriksaan dan pemindahan dilakukan oleh tambah()
    public void pindahKe(Grup indukBaru) {
        indukBaru.tambah(this);
    }

    // daftar anak untuk BFS; Leaf tidak punya anak
    public java.util.List<Komponen> getAnak() {
        return java.util.Collections.emptyList();
    }
}
