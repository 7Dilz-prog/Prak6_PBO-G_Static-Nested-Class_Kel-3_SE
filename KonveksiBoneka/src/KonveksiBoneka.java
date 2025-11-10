// Bagian Anggota ke -1
// 1. Membuat Class Utama
public class KonveksiBoneka {
    // 2. Menambahkan atribut
    public String namaKonveksi;
    public String lokasi;
    public String jenisBoneka;

    // 3. Membuat Construktor
    public KonveksiBoneka(String namaKonveksi, String lokasi, String jenisBoneka){
        this.namaKonveksi = namaKonveksi;
        this.lokasi = lokasi;
        this. jenisBoneka = jenisBoneka;
    }

    // 4. Membuat method
    public void tampilkanInfoKonveksi(){
        System.out.println("Nama Konveksi: " + namaKonveksi);
        System.out.println("Lokasi Konveksi: " + lokasi);
        System.out.println("Jenis Boneka: " + jenisBoneka);
    }
}

// Bagian Anggota ke - 2
// 1. Membuat static nested class Produksi di dalam KonveksiBoneka.
// 2. Membuat Atribut: namaDesainer, jumlahBoneka, estimasiHari, biayaProduksi.
// 3. Constructor dan method tampilkanProduksi().
// 4. Memastikan method dapat diakses langsung via KonveksiBoneka.Produksi tanpa instance outer class.

// Bagian Anggota ke - 3
// 1. Membuat main() untuk membuat instance dari KonveksiBoneka dan KonveksiBoneka.Produksi.
// 2. Menampilkan hasil kombinasi info konveksi dan produksi.
// 3. Menambahkan logika sederhana perhitungan biaya total (misal: biayaProduksi * jumlahBoneka).
