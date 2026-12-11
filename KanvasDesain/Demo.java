public class Demo {
    public static void main(String[] args) {
        Kanvas kanvas = new Kanvas("Kanvas Poster");
        Grup header = new Grup("Grup Header");
        Grup logo = new Grup("Grup Logo");
        Grup ornamen = new Grup("Grup Ornamen");
        Grup isi = new Grup("Grup Isi");
        Grup footer = new Grup("Grup Footer");

        kanvas.tambah(header);
        kanvas.tambah(isi);
        kanvas.tambah(footer);

        header.tambah(logo);
        header.tambah(new Teks("Judul", 120, 20, "SEMINAR TI", 24));
        logo.tambah(new Lingkaran("Bulatan Logo", 40, 40, 30));
        logo.tambah(ornamen);
        ornamen.tambah(new Persegi("Kotak Kecil", 30, 30, 10));
        ornamen.tambah(new Lingkaran("Titik", 50, 50, 5));

        isi.tambah(new Persegi("Bingkai Foto", 50, 150, 200));
        isi.tambah(new Teks("Deskripsi", 50, 370, "Terbuka untuk umum", 14));
        isi.tambah(new Teks("Tanggal", 50, 400, "20 Desember 2026", 14));

        footer.tambah(new Persegi("Kotak Kontak", 20, 500, 60));
        footer.tambah(new Teks("Alamat", 100, 520, "Kampus UNAMIN", 12));

        judul("KONDISI AWAL");
        kanvas.tampilkan("");

        judul("(a) TAMBAH LEAF BARU ke Grup Footer");
        System.out.println("SEBELUM:");
        footer.tampilkan("");
        footer.tambah(new Lingkaran("Ikon Telepon", 20, 570, 8));
        System.out.println("SESUDAH:");
        footer.tampilkan("");

        judul("(b) HAPUS SUBTREE Grup Ornamen");
        System.out.println("SEBELUM:");
        header.tampilkan("");
        logo.hapus(ornamen);
        System.out.println("SESUDAH:");
        header.tampilkan("");

        judul("(c) PINDAHKAN Grup Logo ke Grup Footer");
        System.out.println("SEBELUM:");
        kanvas.tampilkan("");
        logo.pindahKe(footer);
        System.out.println("SESUDAH:");
        kanvas.tampilkan("");

        judul("(d) COBA BUAT SIKLUS: Grup Footer ke dalam Grup Logo");
        System.out.println("SEBELUM:");
        footer.tampilkan("");
        try {
            footer.pindahKe(logo);
        } catch (IllegalArgumentException e) {
            System.out.println("DITOLAK -> " + e.getMessage());
        }
        System.out.println("SESUDAH:");
        footer.tampilkan("");

        judul("(e) BUKTI CACHE DIPERBARUI");
        kanvas.hitungLuas();
        cetakCache("Sebelum perubahan", kanvas, isi, footer, logo);
        System.out.printf("Luas kanvas = %,.2f px2%n", kanvas.hitungLuas());
        logo.tambah(new Persegi("Garis Hias", 10, 10, 20));
        cetakCache("Setelah tambah Garis Hias (20x20) di Grup Logo", kanvas, isi, footer, logo);
        System.out.printf("Luas kanvas = %,.2f px2 (bertambah 400)%n", kanvas.hitungLuas());
        cetakCache("Setelah dihitung ulang", kanvas, isi, footer, logo);

        judul("GESER Grup Footer (dx=10, dy=-20)");
        System.out.println("SEBELUM:");
        footer.tampilkan("");
        footer.geser(10, -20);
        System.out.println("SESUDAH:");
        footer.tampilkan("");

        judul("CARI (BFS)");
        Komponen hasil = kanvas.cari("Bulatan Logo");
        System.out.println(hasil == null ? "Tidak ditemukan"
                : "Ditemukan: " + hasil.getNama() + ", induk: " + hasil.getInduk().getNama());
    }

    static void judul(String s) {
        System.out.println("\n===== " + s + " =====");
    }

    static void cetakCache(String ket, Grup... daftar) {
        System.out.println(ket + ":");
        for (Grup g : daftar) System.out.println("  cache " + g.getNama() + " = " + g.statusCache());
    }
}
