import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Member {
    private String memberId;
    private String name;
    private String email;
    private String phoneNumber;
    private int registrationYear;
    private String membershipType;
    private static int totalMembers = 0;

    // Konstanta
    private static final int CURRENT_YEAR = LocalDate.now().getYear();

    // Constructor Default
    public Member() {
        this.memberId = String.format("MBR%03d", ++totalMembers);
        this.registrationYear = CURRENT_YEAR; // Default tahun sekarang
    }

    // Constructor Parameterized
    public Member(String name, String email, String phoneNumber, int registrationYear, String membershipType) {
        this(); // Panggil default constructor untuk inisialisasi ID dan totalMembers
        if (validateName(name)) this.name = name; else this.name = "INVALID_NAME";
        if (validateEmail(email)) this.email = email; else this.email = "invalid@email.com";
        if (validatePhoneNumber(phoneNumber)) this.phoneNumber = phoneNumber; else this.phoneNumber = "000000000000";
        if (validateRegistrationYear(registrationYear)) this.registrationYear = registrationYear; else this.registrationYear = CURRENT_YEAR;
        if (validateMembershipType(membershipType)) this.membershipType = membershipType; else this.membershipType = "Silver";
    }

    // --- Validasi ---
    public static boolean validateName(String name) { return name != null && !name.trim().isEmpty(); }
    public static boolean validateEmail(String email) { return email != null && email.contains("@") && email.contains("."); }
    public static boolean validatePhoneNumber(String phoneNumber) { return phoneNumber != null && phoneNumber.matches("\\d{10,13}"); }
    public static boolean validateRegistrationYear(int year) { return year >= 2015 && year <= CURRENT_YEAR; }
    public static boolean validateMembershipType(String type) { return type != null && type.matches("(?i)Silver|Gold|Platinum"); }

    // --- Methods ---
    public void displayInfo() {
        String stars = switch (membershipType.toLowerCase()) {
            case "platinum" -> "⭐⭐⭐";
            case "gold" -> "⭐⭐";
            default -> "⭐";
        };
        System.out.println("--------------------------------------------");
        System.out.printf("[%s] %s\n", memberId, name);
        System.out.printf("Email             : %s\n", email);
        System.out.printf("Phone             : %s\n", phoneNumber);
        System.out.printf("Membership        : %s %s\n", membershipType, stars);
        System.out.printf("Tahun Daftar      : %d\n", registrationYear);
        System.out.printf("Durasi Member     : %d tahun\n", getMembershipDuration());
        System.out.printf("Batas Pinjam      : %d buku\n", getMaxBorrowLimit());
        System.out.printf("Diskon Denda      : %.0f%%\n", getMembershipDiscount() * 100);
    }

    public void upgradeMembership(String newType) {
        if (!validateMembershipType(newType)) return;

        String current = this.membershipType.toLowerCase();
        String target = newType.toLowerCase();
        boolean isValidUpgrade = false;

        // Validasi urutan upgrade: Silver -> Gold -> Platinum
        if (current.equals("silver") && target.equals("gold")) isValidUpgrade = true;
        else if (current.equals("gold") && target.equals("platinum")) isValidUpgrade = true;
        else if (current.equals(target)) isValidUpgrade = true; // Boleh upgrade ke tipe yang sama

        if (isValidUpgrade) {
            this.membershipType = newType;
        } else {
            System.err.println("✗ Error: Upgrade keanggotaan tidak valid. Urutan harus Silver → Gold → Platinum.");
        }
    }

    public int getMaxBorrowLimit() {
        return switch (membershipType.toLowerCase()) {
            case "platinum" -> 10;
            case "gold" -> 7;
            default -> 5; // Silver
        };
    }

    public int getMembershipDuration() {
        return CURRENT_YEAR - registrationYear;
    }

    public double getMembershipDiscount() {
        return switch (membershipType.toLowerCase()) {
            case "platinum" -> 0.50; // 50%
            case "gold" -> 0.30; // 30%
            default -> 0.10; // 10% (Silver)
        };
    }

    public static int getTotalMembers() {
        return totalMembers;
    }

    // --- Getters ---
    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public int getRegistrationYear() { return registrationYear; }
    public String getMembershipType() { return membershipType; }

    // --- Setters dengan Validasi ---
    public void setName(String name) { if (validateName(name)) this.name = name; else System.err.println("✗ Error: Nama tidak boleh kosong."); }
    public void setEmail(String email) { if (validateEmail(email)) this.email = email; else System.err.println("✗ Error: Email tidak valid (harus mengandung @ dan .)."); }
    public void setPhoneNumber(String phoneNumber) { if (validatePhoneNumber(phoneNumber)) this.phoneNumber = phoneNumber; else System.err.println("✗ Error: Nomor telepon harus 10-13 digit."); }
    public void setRegistrationYear(int registrationYear) { if (validateRegistrationYear(registrationYear)) this.registrationYear = registrationYear; else System.err.println("✗ Error: Tahun registrasi harus 2015-" + CURRENT_YEAR + "."); }
    public void setMembershipType(String membershipType) { upgradeMembership(membershipType); } // Menggunakan upgradeMembership
}