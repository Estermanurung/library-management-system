import java.time.LocalDate;

public class Book {
    private String bookId;
    private String title;
    private String author;
    private String category;
    private int publicationYear;
    private int totalCopies;
    private int availableCopies;
    private static int totalBooks = 0;

    private static final int CURRENT_YEAR = LocalDate.now().getYear();
    private static final String[] VALID_CATEGORIES = {"Fiction", "Non-Fiction", "Science", "Technology", "History"};

    // Constructor Default
    public Book() {
        this.bookId = String.format("BK%03d", ++totalBooks);
        this.availableCopies = 0;
        this.totalCopies = 0;
    }

    // Constructor Parameterized
    public Book(String title, String author, String category, int publicationYear, int totalCopies) {
        this(); // Panggil default constructor untuk inisialisasi ID dan totalBooks

        if (validateTitle(title)) this.title = title; else this.title = "UNKNOWN TITLE";
        if (validateAuthor(author)) this.author = author; else this.author = "UNKNOWN AUTHOR";
        if (validateCategory(category)) this.category = category; else this.category = "OTHER";
        if (validatePublicationYear(publicationYear)) this.publicationYear = publicationYear; else this.publicationYear = CURRENT_YEAR;

        // Atur copies, validasi dilakukan di setter/constructor
        this.totalCopies = totalCopies >= 0 ? totalCopies : 0;
        this.availableCopies = totalCopies >= 0 ? totalCopies : 0;
    }

    // --- Validasi ---
    public static boolean validateTitle(String title) { return title != null && !title.trim().isEmpty(); }
    public static boolean validateAuthor(String author) { return author != null && !author.trim().isEmpty(); }
    public static boolean validateCategory(String category) {
        if (category == null) return false;
        for (String valid : VALID_CATEGORIES) {
            if (valid.equalsIgnoreCase(category)) return true;
        }
        return false;
    }
    public static boolean validatePublicationYear(int year) { return year >= 1900 && year <= CURRENT_YEAR; }
    public static boolean validateCopies(int total, int available) { return total >= 0 && available >= 0 && available <= total; }

    // --- Methods ---
    public void displayBookInfo() {
        String status = getAvailabilityStatus();
        String releaseStatus = isNewRelease() ? " [NEW RELEASE]" : "";

        System.out.println("--------------------------------------------");
        System.out.printf("[%s] %s\n", bookId, title);
        System.out.printf("Penulis           : %s\n", author);
        System.out.printf("Kategori          : %s\n", category);
        System.out.printf("Tahun Terbit      : %d\n", publicationYear);
        System.out.printf("Umur Buku         : %d tahun\n", getBookAge());
        System.out.printf("Total Copy        : %d eksemplar\n", totalCopies);
        System.out.printf("Tersedia          : %d eksemplar | Status: %s%s\n", availableCopies, status, releaseStatus);
    }

    public boolean borrowBook() {
        if (availableCopies > 0) {
            availableCopies--;
            System.out.println("   ✓ Status Buku: Eksemplar tersedia berkurang menjadi " + availableCopies);
            return true;
        }
        System.err.println("   ✗ Error: Buku " + title + " tidak tersedia untuk dipinjam (0 eksemplar).");
        return false;
    }

    public void returnBook() {
        if (availableCopies < totalCopies) {
            availableCopies++;
            System.out.println("   ✓ Status Buku: Eksemplar tersedia bertambah menjadi " + availableCopies);
        }
    }

    public int getBookAge() {
        return CURRENT_YEAR - publicationYear;
    }

    public boolean isNewRelease() {
        return getBookAge() <= 2; // Terbit dalam 2 tahun terakhir
    }

    public String getAvailabilityStatus() {
        if (availableCopies == 0) return "Tidak Tersedia ❌";
        if (availableCopies <= 5) return "Terbatas ⚠️";
        return "Banyak Tersedia ✓";
    }

    public static int getTotalBooks() {
        return totalBooks;
    }

    // --- Getters ---
    public String getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public int getPublicationYear() { return publicationYear; }
    public boolean isAvailable() { return availableCopies > 0; }
    public int getTotalCopies() { return totalCopies; }
    public int getAvailableCopies() { return availableCopies; }

    // --- Setters ---
    public void setTitle(String title) { if (validateTitle(title)) this.title = title; else System.err.println("✗ Error: Judul tidak boleh kosong."); }
    public void setAuthor(String author) { if (validateAuthor(author)) this.author = author; else System.err.println("✗ Error: Penulis tidak boleh kosong."); }
    public void setCategory(String category) { if (validateCategory(category)) this.category = category; else System.err.println("✗ Error: Kategori tidak valid."); }
    public void setPublicationYear(int publicationYear) { if (validatePublicationYear(publicationYear)) this.publicationYear = publicationYear; else System.err.println("✗ Error: Tahun terbit harus 1900-" + CURRENT_YEAR + "."); }
    public void setTotalCopies(int totalCopies) {
        if (validateCopies(totalCopies, this.availableCopies)) {
            this.totalCopies = totalCopies;
        } else {
            System.err.println("✗ Error: Total copies harus >= 0 dan available copies tidak boleh melebihi total.");
        }
    }
    public void setAvailableCopies(int availableCopies) {
        if (validateCopies(this.totalCopies, availableCopies)) {
            this.availableCopies = availableCopies;
        } else {
            System.err.println("✗ Error: Available copies harus >= 0 dan tidak boleh melebihi total copies.");
        }
    }
}