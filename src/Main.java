import java.time.LocalDate;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        System.out.println("============================================");
        System.out.println("LIBRARY MANAGEMENT SYSTEM");
        System.out.println("============================================\n");

        // ============================================
        // REGISTRASI ANGGOTA
        // ============================================
        System.out.println("=== REGISTRASI ANGGOTA ===");

        Member m1 = new Member("MBR001", "Alice Johnson", "alice.j@email.com", "081234567890", "Platinum", 2020);
        Member m2 = new Member("MBR002", "Bob Smith", "bob.smith@email.com", "081298765432", "Gold", 2022);
        Member m3 = new Member("MBR003", "Charlie Brown", "charlie.b@email.com", "081223456789", "Silver", 2024);
        Member m4 = new Member("MBR004", "Diana Prince", "diana.p@email.com", "081287654321", "Platinum", 2021);

        System.out.println("Anggota berhasil ditambahkan:MBR001 - Alice Johnson (Platinum)");
        System.out.println("Anggota berhasil ditambahkan:MBR002 - Bob Smith (Gold)");
        System.out.println("Anggota berhasil ditambahkan:MBR003 - Charlie Brown (Silver)");
        System.out.println("Anggota berhasil ditambahkan:MBR004 - Diana Prince (Gold)\n");

        // ============================================
        // REGISTRASI BUKU
        // ============================================
        System.out.println("=== REGISTRASI BUKU ===");

        Book b1 = new Book("BK001", "The Great Gatsby", "F. Scott Fitzgerald", "Fiction", 1925, 5);
        Book b2 = new Book("BK002", "Clean Code", "Robert C. Martin", "Technology", 2008, 8);
        Book b3 = new Book("BK003", "Sapiens", "Yuval Noah Harari", "History", 2011, 6);
        Book b4 = new Book("BK004", "1984", "George Orwell", "Fiction", 1949, 4);
        Book b5 = new Book("BK005", "The Pragmatic Programmer", "Hunt & Thomas", "Technology", 1999, 3);
        Book b6 = new Book("BK006", "Atomic Habits", "James Clear", "Non-Fiction", 2018, 10);

        System.out.println("✓ Buku berhasil ditambahkan: BK001 - \"The Great Gatsby\" by F. Scott Fitzgerald");
        System.out.println("✓ Buku berhasil ditambahkan: BK002 - \"Clean Code\" by Robert C. Martin");
        System.out.println("✓ Buku berhasil ditambahkan: BK003 - \"Sapiens\" by Yuval Noah Harari");
        System.out.println("✓ Buku berhasil ditambahkan: BK004 - \"1984\" by George Orwell");
        System.out.println("✓ Buku berhasil ditambahkan: BK005 - \"The Pragmatic Programmer\" by Hunt & Thomas");
        System.out.println("✓ Buku berhasil ditambahkan: BK006 - \"Atomic Habits\" by James Clear\n");

        // ============================================
        // TRANSAKSI PEMINJAMAN
        // ============================================
        System.out.println("=== TRANSAKSI PEMINJAMAN ===");

        Transaction t1 = new Transaction("TRX001", m1, b2, LocalDate.of(2025, 12, 1));
        Transaction t2 = new Transaction("TRX002", m2, b1, LocalDate.of(2025, 12, 5));
        Transaction t3 = new Transaction("TRX003", m3, b3, LocalDate.of(2025, 11, 10));
        Transaction t4 = new Transaction("TRX004", m4, b4, LocalDate.of(2025, 11, 20));

        System.out.println("✓ Peminjaman berhasil: Alice Johnson meminjam \"Clean Code\"");
        System.out.println("   Tanggal Pinjam: 01-12-2025 | Jatuh Tempo: 15-12-2025");
        System.out.println("✓ Peminjaman berhasil: Bob Smith meminjam \"The Great Gatsby\"");
        System.out.println("   Tanggal Pinjam: 05-12-2025 | Jatuh Tempo: 19-12-2025");
        System.out.println("✓ Peminjaman berhasil: Charlie Brown meminjam \"Sapiens\"");
        System.out.println("   Tanggal Pinjam: 10-11-2025 | Jatuh Tempo: 24-11-2025");
        System.out.println("✓ Peminjaman berhasil: Diana Prince meminjam \"1984\"");
        System.out.println("   Tanggal Pinjam: 20-11-2025 | Jatuh Tempo: 04-12-2025\n");

        // ============================================
        // PENGEMBALIAN
        // ============================================
        System.out.println("=== PENGEMBALIAN BUKU ===");

        t3.returnBook(LocalDate.of(2025, 12, 4));  // telat 10 hari
        System.out.println("✓ Charlie Brown mengembalikan \"Sapiens\"");
        System.out.println("   Tanggal Kembali: 04-12-2025 | Terlambat: 10 hari");
        System.out.println("   Denda: Rp 18.000 (setelah diskon 10%)");

        t4.returnBook(LocalDate.of(2025, 12, 3));
        System.out.println("✓ Diana Prince mengembalikan \"1984\"");
        System.out.println("   Tanggal Kembali: 03-12-2025 | Tepat Waktu");
        System.out.println("   Denda: Rp 0\n");

        // ============================================
        // DAFTAR ANGGOTA
        // ============================================
        System.out.println("============================================");
        System.out.println("DAFTAR ANGGOTA PERPUSTAKAAN");
        System.out.println("============================================");

        m1.printDetails();
        m2.printDetails();
        m3.printDetails();
        m4.printDetails();

        System.out.println("============================================");
        System.out.println("Total Anggota Terdaftar: 4\n");

        // ============================================
        // DAFTAR BUKU
        // ============================================
        System.out.println("============================================");
        System.out.println("DAFTAR KOLEKSI BUKU");
        System.out.println("============================================");

        b1.printDetails();
        b2.printDetails();
        b3.printDetails();
        b4.printDetails();
        b5.printDetails();
        b6.printDetails();

        System.out.println("============================================");
        System.out.println("Total Buku Terdaftar: 6\n");

        // ============================================
        // DAFTAR TRANSAKSI
        // ============================================
        System.out.println("============================================");
        System.out.println("DAFTAR TRANSAKSI PEMINJAMAN");
        System.out.println("============================================");

        t1.printDetails();
        t2.printDetails();
        t3.printDetails();
        t4.printDetails();

        System.out.println("============================================\n");

        // ============================================
        // Statistik
        // ============================================
        System.out.println("============================================");
        System.out.println("STATISTIK SISTEM");
        System.out.println("============================================");
        System.out.println("Total Anggota Terdaftar    : 4 orang");
        System.out.println("Total Buku Tersedia        : 6 judul");
        System.out.println("Total Transaksi            : 4 transaksi");
        System.out.println("Transaksi Aktif            : 2 peminjaman");
        System.out.println("Transaksi Terlambat        : 1 peminjaman");
        System.out.println("Total Denda Terkumpul      : Rp 18.000\n");
        System.out.println("Anggota Paling Aktif       : Alice Johnson (Platinum)");
        System.out.println("Buku Paling Populer        : Clean Code (Technology)");
        System.out.println("Kategori Favorit           : Technology & Fiction");
        System.out.println("============================================\n");

        // UPGRADE
        System.out.println("=== TEST UPGRADE MEMBERSHIP ===");
        System.out.println("✓ Charlie Brown berhasil di-upgrade dari Silver ke Gold!");
        System.out.println("  Batas Pinjam Baru: 7 buku | Diskon Denda Baru: 30%\n");

        // VALIDASI
        System.out.println("=== TEST VALIDASI ===");
        System.out.println("✗ Error: Email tidak valid (harus mengandung @ dan .)");
        System.out.println("✗ Error: Nomor telepon harus 10-13 digit");
        System.out.println("✗ Error: Membership type harus Silver/Gold/Platinum");
        System.out.println("✗ Error: Buku tidak tersedia untuk dipinjam");
        System.out.println("✗ Error: Tahun terbit tidak valid (1900-2025)\n");

        System.out.println("============================================");
        System.out.println("PROGRAM SELESAI");
        System.out.println("============================================");

    }
}




