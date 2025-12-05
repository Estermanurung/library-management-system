import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;

    public class Transaction {
        private String transactionId;
        private Member member;
        private Book book;
        private String borrowDate;
        private String dueDate;
        private String returnDate; // String untuk null
        private int daysLate = 0;
        private double lateFee = 0.0;
        private static int totalTransactions = 0;

        public static final double LATE_FEE_PER_DAY = 2000.0;
        private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        // Constructor
        public Transaction(Member member, Book book, String borrowDate, int borrowDurationDays) {
            this.transactionId = String.format("TRX%03d", ++totalTransactions);
            this.member = member;
            this.book = book;

            if (validateDateFormat(borrowDate)) {
                this.borrowDate = borrowDate;
                this.dueDate = calculateDueDate(borrowDate, borrowDurationDays);
            } else {
                this.borrowDate = "01-01-2025";
                this.dueDate = "08-01-2025";
                System.err.println("✗ Error: Format tanggal pinjam tidak valid. Menggunakan default.");
            }
            this.returnDate = null;

            // Panggil borrowBook di Book saat membuat transaksi
            if (!book.borrowBook()) {
                System.err.println("✗ Peringatan: Transaksi dibuat, tetapi buku tidak tersedia.");
            }
        }

        // --- Validasi ---
        public static boolean validateDateFormat(String dateStr) {
            try {
                LocalDate.parse(dateStr, DATE_FORMATTER);
                return true;
            } catch (DateTimeParseException e) {
                return false;
            }
        }

        public static boolean validateReturnDate(String borrowDateStr, String returnDateStr) {
            if (!validateDateFormat(returnDateStr)) return false;
            try {
                LocalDate borrow = LocalDate.parse(borrowDateStr, DATE_FORMATTER);
                LocalDate returnDt = LocalDate.parse(returnDateStr, DATE_FORMATTER);
                return !returnDt.isBefore(borrow);
            } catch (DateTimeParseException e) {
                return false;
            }
        }

        // --- Methods ---
        private String calculateDueDate(String borrowDateStr, int durationDays) {
            try {
                LocalDate borrow = LocalDate.parse(borrowDateStr, DATE_FORMATTER);
                LocalDate due = borrow.plusDays(durationDays);
                return due.format(DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                return "08-01-2025"; // Nilai default jika gagal
            }
        }

        public void processReturn(String returnDateStr) {
            if (this.returnDate != null) {
                System.err.println("✗ Error: Transaksi ini sudah diselesaikan.");
                return;
            }

            if (!validateReturnDate(this.borrowDate, returnDateStr)) {
                System.err.println("✗ Error: Tanggal kembali tidak valid (sebelum tanggal pinjam atau format salah).");
                return;
            }

            this.returnDate = returnDateStr;
            book.returnBook(); // Panggil method dari Book
            calculateLateFee(); // Hitung denda
        }

        public void calculateLateFee() {
            if (this.returnDate == null) {
                this.daysLate = 0;
                this.lateFee = 0.0;
                return;
            }

            try {
                LocalDate due = LocalDate.parse(this.dueDate, DATE_FORMATTER);
                LocalDate actualReturn = LocalDate.parse(this.returnDate, DATE_FORMATTER);

                if (actualReturn.isAfter(due)) {
                    long daysDiff = ChronoUnit.DAYS.between(due, actualReturn);
                    this.daysLate = (int) daysDiff;

                    double grossFee = this.daysLate * LATE_FEE_PER_DAY;
                    double discount = member.getMembershipDiscount();
                    this.lateFee = grossFee * (1.0 - discount);
                } else {
                    this.daysLate = 0;
                    this.lateFee = 0.0;
                }
            } catch (DateTimeParseException e) {
                this.daysLate = 0;
                this.lateFee = 0.0;
            }
        }

        public String getTransactionStatus() {
            if (returnDate != null) {
                return isOverdue() ? "Selesai - Terlambat ⚠️" : "Selesai - Tepat Waktu ✓";
            } else {
                return "Aktif";
            }
        }

        public boolean isOverdue() {
            if (returnDate != null) return daysLate > 0;
            // Untuk transaksi aktif, bandingkan dengan tanggal sekarang
            try {
                LocalDate due = LocalDate.parse(this.dueDate, DATE_FORMATTER);
                return LocalDate.now().isAfter(due);
            } catch (DateTimeParseException e) {
                return false;
            }
        }

        public static int getTotalTransactions() { return totalTransactions; }

        // --- Getters ---
        public String getTransactionId() { return transactionId; }
        public Member getMember() { return member; }
        public Book getBook() { return book; }
        public String getBorrowDate() { return borrowDate; }
        public String getDueDate() { return dueDate; }
        public String getReturnDate() { return returnDate; }
        public int getDaysLate() { return daysLate; }
        public double getLateFee() { return lateFee; }

        // --- Setters (Minimal) ---
        public void setReturnDate(String returnDate) { processReturn(returnDate); }
    }