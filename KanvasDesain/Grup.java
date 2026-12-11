import java.util.*;

// Composite: boleh berisi Bentuk maupun Grup lain
public class Grup extends Komponen {
    private final List<Komponen> anak = new ArrayList<>();
    private Double cacheLuas;   // null = belum dihitung / sudah tidak berlaku

    public Grup(String nama) { super(nama); }

    public void tambah(Komponen k) {
        // 1. validasi dulu
        if (!k.bolehPunyaInduk()) {
            throw new IllegalArgumentException(k.nama + " adalah root, tidak bisa dipindah");
        }
        if (k == this || adalahKeturunanDari(k)) {
            throw new IllegalArgumentException("Siklus: " + k.nama + " tidak bisa masuk ke " + nama);
        }
        // 2. lepas dari induk lama (satu objek satu induk)
        if (k.induk != null) k.induk.hapus(k);
        // 3. pasang
        anak.add(k);
        k.induk = this;
        invalidasi();
    }

    public void hapus(Komponen k) {
        if (anak.remove(k)) {
            k.induk = null;
            invalidasi();
        }
    }

    // batalkan cache dari simpul ini sampai root
    private void invalidasi() {
        for (Grup g = this; g != null; g = g.induk) {
            g.cacheLuas = null;
        }
    }

    @Override
    public double hitungLuas() {
        if (cacheLuas == null) {
            double total = 0;
            for (Komponen k : anak) total += k.hitungLuas();
            cacheLuas = total;
        }
        return cacheLuas;
    }

    @Override
    public void geser(double dx, double dy) {
        for (Komponen k : anak) k.geser(dx, dy);
    }

    // DFS
    @Override
    public void tampilkan(String indent) {
        System.out.printf("%s+ %s [total luas=%,.2f px2]%n", indent, nama, hitungLuas());
        for (Komponen k : anak) k.tampilkan(indent + "    ");
    }

    // BFS
    public Komponen cari(String dicari) {
        Deque<Komponen> antrean = new ArrayDeque<>();
        antrean.add(this);
        while (!antrean.isEmpty()) {
            Komponen k = antrean.poll();
            if (k.nama.equalsIgnoreCase(dicari)) return k;
            antrean.addAll(k.getAnak());
        }
        return null;
    }

    @Override
    public List<Komponen> getAnak() { return Collections.unmodifiableList(anak); }

    public String statusCache() { return cacheLuas == null ? "kosong" : "tersimpan"; }
}
