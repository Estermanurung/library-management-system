import java.time.Year;

public class Book {
    private String code;
    private String title;
    private String author;
    private String category;
    private int year;
    private int totalCopies;
    private int availableCopies;

    public Book(String code, String title, String author, String category, int year, int totalCopies) {
        this.code = code;
        this.title = title;
        this.author = author;
        this.category = category;
        this.year = year;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
    }

    public String getCode() {return code;}
    public String getTitle() {return title;}
    public String getCategory() {return category;}
    public int getAvailableCopies() {return availableCopies;}

    public void borrow() {availableCopies--;}
    public void returnBook() {availableCopies++;}

    public void printDetails() {
        System.out.println("[" + code + "]" + title);
        System.out.println("Penulis  :" + author);
        System.out.println("Kategori :" + category);
        System.out.println("Tahun Terbit :"+year);
        System.out.println("Umur Buku  :"+ (Year.now().getValue() - year)+ "tahun");
        System.out.println("Total Copy  :" + totalCopies + "eksemplar");
        System.out.println("Tersedia  :" + availableCopies + "eksemplar status");

        if (availableCopies >= 7) System.out.println("Banyak Tersedia");
        else System.out.println("Teratas");

        if (Year.now().getValue()-year >=7) System.out.println("[NEW RELEASE]");

        System.out.println();
        System.out.println("========================================================");

    }

    }