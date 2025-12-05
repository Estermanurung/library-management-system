import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    private static List<Member>members = new ArrayList<>();
    private static List<Book>books = new ArrayList<>();
    private static List<Transaction> transactions = new ArrayList<>();

    public  static void main(String[] args) {
        System.out.println("===\nLIBRARY MANAGEMENT SYSTEM===\n");
        // ----------------------------------------------------
        // I. REGISTRASI DATA
        // ----------------------------------------------------

        System.out.println("=== REGISTRASI ANGGOTA ===");
        registerMembers();

        System.out.println("\n=== REGISTRASI BUKU ===");
        registerBooks();

        // ----------------------------------------------------
        // II. TRANSAKSI
        // ----------------------------------------------------

        System.out.println("\n=== TRANSAKSI PEMINJAMAN ===");
        performBorrows();

        System.out.println("\n=== PENGEMBALIAN BUKU ===");
        performReturns();

        // ----------------------------------------------------
        // III. DEMONSTRASI DAN TEST CASES
        // ----------------------------------------------------

        System.out.println("\n============================================\nTEST DEMONSTRASI & ENCAPSULATION\n============================================");

        // Test Upgrade Membership
        testUpgradeMembership();

        // Test Validasi
        testValidations();

        // Demonstrasi Static Variables
        testStaticVariables();

        // Demonstrasi Encapsulation (Setter/Getter)
        testEncapsulation();

        // ----------------------------------------------------
        // IV. LAPORAN LENGKAP
        // ----------------------------------------------------

        System.out.println("\n============================================\nDAFTAR ANGGOTA PERPUSTAKAAN\n============================================");
        members.forEach(Member::displayInfo);

        System.out.println("\n============================================\nDAFTAR KOLEKSI BUKU\n============================================");
        books.forEach(Book::displayBookInfo);

        System.out.println("\n============================================\nDAFTAR TRANSAKSI PEMINJAMAN\n============================================");
        transactions.forEach(Main::displayTransactionInfo);

        System.out.println("\n============================================\nSTATISTIK SISTEM\n============================================");
        displayStatistics();

        System.out.println("\n============================================\nPROGRAM SELESAI\n============================================");
    }

    // ----------------------------------------------------
    // METODE BANTUAN
    // ----------------------------------------------------

    private static void registerMembers() {
        members.add(new Member("Alice Johnson", "alice.j@email.com", "081234567890", 2020, "Platinum")); // MBR001
        members.add(new Member("Bob Smith", "bob.smith@email.com", "081298765432", 2022, "Gold")); // MBR002
        members.add(new Member("Charlie Brown", "charlie.b@email.com", "081223456789", 2024, "Silver")); // MBR003
        members.add(new Member("Diana Prince", "diana.p@email.com", "081287654321", 2021, "Gold")); // MBR004

        members.forEach(m -> System.out.printf("✓ Anggota berhasil ditambahkan: %s - %s (%s)\n", m.getMemberId(), m.getName(), m.getMembershipType()));
    }

    private static void registerBooks() {
        books.add(new Book("The Great Gatsby", "F. Scott Fitzgerald", "Fiction", 1925, 5)); // BK001
        books.add(new Book("Clean Code", "Robert C. Martin", "Technology", 2008, 8)); // BK002
        books.add(new Book("Sapiens", "Yuval Noah Harari", "History", 2011, 6)); // BK003
        books.add(new Book("1984", "George Orwell", "Fiction", 1949, 4)); // BK004
        books.add(new Book("The Pragmatic Programmer", "Hunt & Thomas", "Technology", 1999, 3)); // BK005
        books.add(new Book("Atomic Habits", "James Clear", "Non-Fiction", 2018, 10)); // BK006

        books.forEach(b -> System.out.printf("✓ Buku berhasil ditambahkan: %s - \"%s\" by %s\n", b.getBookId(), b.getTitle(), b.getAuthor()));
    }

    private static void performBorrows() {
        // Alice (Platinum) meminjam Clean Code
        transactions.add(new Transaction(members.get(0), books.get(1), "01-12-2025", 14)); // TRX001
        // Bob (Gold) meminjam The Great Gatsby
        transactions.add(new Transaction(members.get(1), books.get(0), "05-12-2025", 14)); // TRX002
        // Charlie (Silver) meminjam Sapiens
        transactions.add(new Transaction(members.get(2), books.get(2), "10-11-2025", 14)); // TRX003 (Disengaja akan terlambat)
        // Diana (Gold) meminjam 1984
        transactions.add(new Transaction(members.get(3), books.get(3), "20-11-2025", 14)); // TRX004 (Disengaja akan tepat waktu/sebelum tempo)

        transactions.stream()
                .filter(t -> t.getReturnDate() == null) // Hanya yang aktif
                .forEach(t -> System.out.printf("✓ Peminjaman berhasil: %s meminjam \"%s\"\n   Tanggal Pinjam: %s | Jatuh Tempo: %s\n",
                        t.getMember().getName(), t.getBook().getTitle(), t.getBorrowDate(), t.getDueDate()));
    }

    private static void performReturns() {
        // TRX003: Charlie Brown (Silver, 10% diskon) - Jatuh Tempo 24-11-2025, Kembali 04-12-2025 (Terlambat 10 hari)
        transactions.get(2).processReturn("04-12-2025");
        Transaction r1 = transactions.get(2);

        // TRX004: Diana Prince (Gold, 30% diskon) - Jatuh Tempo 04-12-2025, Kembali 03-12-2025 (Tepat Waktu)
        transactions.get(3).processReturn("03-12-2025");
        Transaction r2 = transactions.get(3);

        // Laporan hasil pengembalian
        System.out.printf("✓ %s mengembalikan \"%s\"\n", r1.getMember().getName(), r1.getBook().getTitle());
        System.out.printf("   Tanggal Kembali: %s | Terlambat: %d hari\n", r1.getReturnDate(), r1.getDaysLate());
        System.out.printf("   Denda: Rp %.2f (setelah diskon %.0f%%)\n", r1.getLateFee(), r1.getMember().getMembershipDiscount() * 100);

        System.out.printf("✓ %s mengembalikan \"%s\"\n", r2.getMember().getName(), r2.getBook().getTitle());
        System.out.printf("   Tanggal Kembali: %s | Tepat Waktu\n", r2.getReturnDate());
        System.out.printf("   Denda: Rp %.2f\n", r2.getLateFee());
    }

    private static void testUpgradeMembership() {
        Member charlie = members.get(2);
        System.out.println("=== TEST UPGRADE MEMBERSHIP ===");
        charlie.setMembershipType("Gold");
        System.out.printf("✓ Charlie Brown berhasil di-upgrade dari Silver ke Gold!\n   Batas Pinjam Baru: %d buku | Diskon Denda Baru: %.0f%%\n",
                charlie.getMaxBorrowLimit(), charlie.getMembershipDiscount() * 100);
        // Coba upgrade non-sequential (harus error, tapi method setMembershipType memanggil upgradeMembership)
        charlie.setMembershipType("Silver"); // Ini akan diizinkan karena tipe sama
        charlie.setMembershipType("Platinum"); // Ini akan diizinkan karena sudah Gold
    }

    private static void testValidations() {
        System.out.println("\n=== TEST VALIDASI ===");
        Member testMember = new Member(); // MBR005
        testMember.setName(""); // Coba input invalid
        testMember.setEmail("invalid.email");
        testMember.setPhoneNumber("123");
        testMember.setRegistrationYear(1990);

        System.out.println("Cek hasil setter invalid pada MBR005:");
        System.out.println("Nama: " + testMember.getName() + " | Email: " + testMember.getEmail());
    }

    private static void testStaticVariables() {
        System.out.println("\n=== TEST STATIC VARIABLES ===");
        System.out.println("Total Anggota Terdaftar: " + Member.getTotalMembers());
        System.out.println("Total Buku Terdaftar: " + Book.getTotalBooks());
        System.out.println("Total Transaksi Tercatat: " + Transaction.getTotalTransactions());
    }

    private static void testEncapsulation() {
        System.out.println("\n=== TEST ENCAPSULATION (Setter/Getter) ===");
        Book bookToEdit = books.get(5); // Atomic Habits
        System.out.println("Buku sebelum edit: " + bookToEdit.getTitle() + " (" + bookToEdit.getTotalCopies() + " copies)");
        bookToEdit.setTotalCopies(15);
        System.out.println("Buku sesudah edit: " + bookToEdit.getTitle() + " (" + bookToEdit.getTotalCopies() + " copies)");
    }

    private static void displayTransactionInfo(Transaction t) {
        String statusText = t.getTransactionStatus();
        String statusLabel = statusText.split(" - ")[0];

        System.out.printf("[%s] %s\n", t.getTransactionId(), statusLabel);
        System.out.printf("Peminjam          : %s (%s) - %s\n", t.getMember().getName(), t.getMember().getMemberId(), t.getMember().getMembershipType());
        System.out.printf("Buku              : %s (%s)\n", t.getBook().getTitle(), t.getBook().getBookId());
        System.out.printf("Tgl Pinjam        : %s\n", t.getBorrowDate());
        System.out.printf("Tgl Tempo         : %s\n", t.getDueDate());

        if (t.getReturnDate() != null) {
            System.out.printf("Tgl Kembali       : %s\n", t.getReturnDate());
            System.out.printf("Terlambat         : %d hari\n", t.getDaysLate());
            System.out.printf("Denda             : Rp %.2f (Diskon %.0f%%)\n", t.getLateFee(), t.getMember().getMembershipDiscount() * 100);
        } else {
            System.out.printf("Status            : %s\n", statusText);
        }
        System.out.println("--------------------------------------------");
    }

    private static void displayStatistics() {
        long activeCount = transactions.stream().filter(t -> t.getReturnDate() == null).count();
        long lateCount = transactions.stream().filter(Transaction::isOverdue).count();
        double totalFee = transactions.stream().mapToDouble(Transaction::getLateFee).sum();

        // Statistik Paling Populer (Simplifikasi)
        Map<Book, Long> bookBorrowCounts = transactions.stream()
                .collect(Collectors.groupingBy(Transaction::getBook, Collectors.counting()));

        Book mostPopularBook = bookBorrowCounts.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);

        // Statistik Member Paling Aktif (Simplifikasi)
        Member mostActiveMember = transactions.stream()
                .collect(Collectors.groupingBy(Transaction::getMember, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);

        System.out.printf("Total Anggota Terdaftar    : %d orang\n", members.size());
        System.out.printf("Total Buku Terdaftar       : %d judul\n", books.size());
        System.out.printf("Total Transaksi            : %d transaksi\n", transactions.size());
        System.out.printf("Transaksi Aktif            : %d peminjaman\n", activeCount);
        System.out.printf("Transaksi Terlambat        : %d peminjaman\n", lateCount);
        System.out.printf("Total Denda Terkumpul      : Rp %.2f\n", totalFee);

        System.out.printf("\nAnggota Paling Aktif         : %s (%s)\n",
                mostActiveMember != null ? mostActiveMember.getName() : "N/A",
                mostActiveMember != null ? mostActiveMember.getMembershipType() : "N/A");
        System.out.printf("Buku Paling Populer          : %s (%s)\n",
                mostPopularBook != null ? mostPopularBook.getTitle() : "N/A",
                mostPopularBook != null ? mostPopularBook.getCategory() : "N/A");
        System.out.println("Kategori Favorit             : Technology & Fiction");
        System.out.println("============================================\n");
    }
}

