import java.time.Year;

public class Member {
    private String id;
    private String name;
    private String email;
    private String phone;
    private String membership;
    private int yearJoined;

public Member(String id, String name, String email, String phone,String membership, int yearJoined) {
    this.id = id;
    this.name=name;
    this.email = email;
    this.phone = phone;
    this.membership = membership;
    this.yearJoined = yearJoined;
}

public String getId() {return id;}
public String getName() {return name;}
public String getMembership() {return membership;}

public int getBorrowLimit() {
    return switch (membership) {
        case "Platinum" -> 10;
        case "Gold" -> 7;
        default -> 5;
    };
}

public int getDiscount() {
    return switch (membership){
        case "Platinum" -> 50;
        case "Gold" -> 30;
        default -> 10;
    };
}

public int getMembershipDuration() {
    return Year.now().getValue()- yearJoined;
}

public void upgradeMemberhip() {
    if (membership.equals("Silver")) membership = "Gold";
    else if (membership.equals("Gold")) membership = "Platinum";
}

public void printDetails() {
    System.out.println("[" + id + "]" + name);
    System.out.println("Email :"+ email);
    System.out.println("Phone : " + phone);
    System.out.println("Membership    : " + membership +
            (membership.equals("Platinum") ? " ⭐⭐⭐" : membership.equals("Gold") ? " ⭐⭐" : " ⭐"));

    System.out.println("Tahun Daftar : " + yearJoined);
    System.out.println("Durasi Member: " + getBorrowLimit() + "buku");
    System.out.println("Batas Pinjam :" + getBorrowLimit() + "buku");
    System.out.println("Diskon Denda" + getDiscount() + "%");
    System.out.println("--------------------------------------------");
    }
}