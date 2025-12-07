import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Transaction {
    private String id;
    private Member member;
    private Book book;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private boolean returned;
    private int lateDays;
    private int fine;

    public Transaction(String id, Member m, Book b, LocalDate date) {
        this.id = id;
        this.member = m;
        this.book = b;
        this.borrowDate = date;
        this.dueDate = borrowDate.plusDays(14);
        this.returned = false;

        b.borrow();
    }

    public void returnBook(LocalDate date) {
        this.returnDate = date;
        this.returned = true;
        book.returnBook();

        lateDays = (int) ChronoUnit.DAYS.between(dueDate, returnDate);
        if (lateDays < 0) lateDays = 0;

        int rawFine = lateDays * 2000;
        fine = rawFine - (rawFine * member.getDiscount() / 100);
    }

    public void printDetails() {
        if (!returned) {
            long sisa = ChronoUnit.DAYS.between(LocalDate.now(), dueDate);
            System.out.println("[" + id + "] AKTIF");
            System.out.println("Peminjam      : " + member.getName() + " (" + member.getId() + ") - " + member.getMembership());
            System.out.println("Buku          : " + book.getTitle() + " (" + book.getCode() + ")");
            System.out.println("Tgl Pinjam    : " + borrowDate);
            System.out.println("Tgl Tempo     : " + dueDate);
            System.out.println("Status        : Masih Dipinjam (" + sisa + " hari lagi)");
            System.out.println("--------------------------------------------");
        } else {
            System.out.println("[" + id + "] " + (lateDays > 0 ? "SELESAI - TERLAMBAT ⚠" : "SELESAI - TEPAT WAKTU ✓"));
            System.out.println("Peminjam      : " + member.getName() + " (" + member.getId() + ") - " + member.getMembership());
            System.out.println("Buku          : " + book.getTitle() + " (" + book.getCode() + ")");
            System.out.println("Tgl Pinjam    : " + borrowDate);
            System.out.println("Tgl Tempo     : " + dueDate);
            System.out.println("Tgl Kembali   : " + returnDate);
            System.out.println("Terlambat     : " + lateDays + " hari");
            System.out.println("Denda         : Rp " + fine);
            System.out.println("--------------------------------------------");
        }
    }
}