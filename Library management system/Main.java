import java.util.*;

public class Main {
    static Scanner scanner=new Scanner(System.in);
    public void main(String[] args) {
        Library library = new Library();

        Book b1 = new Book("B001", "Clean Code", 2008, "Robert Martin", "9780132350884", 464);
        Book b2 = new Book("B002", "Effective Java", 2018, "Joshua Bloch", "9780134685991", 416);
        Magazine m1 = new Magazine("M001", "National Geographic", 2024, 12, "NatGeo Society");
        DVD d1 = new DVD("D001", "Inception", 2010, "Christopher Nolan", 148);

        library.addItem(b1);
        library.addItem(b2);
        library.addItem(m1);
        library.addItem(d1);


        Member ahmed = new Member("P001", "Ahmed Ali", "ahmed@mail.com", "01012345678", MembershipType.STUDENT);
        Member sara = new Member("P002", "Sara Hassan", "sara@mail.com", "01098765432", MembershipType.PREMIUM);

        library.registerMember(ahmed);
        library.registerMember(sara);

        System.out.println("===== Test 1: Successful borrow =====");
        try {
            library.borrowItem("P001", "B001");
            System.out.println("Ahmed borrowed Clean Code");
            ahmed.displayInfo();
        } catch (ItemNotFoundException | MemberLimitExceededException | ItemNotAvailableException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n===== Test 2: Borrow an unavailable item =====");
        try {
            library.borrowItem("P002", "B001");   // Ahmed already has it
            System.out.println("Sara borrowed Clean Code");
        } catch (ItemNotFoundException | MemberLimitExceededException | ItemNotAvailableException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n===== Test 3: Exceed the member limit (STUDENT = 3) =====");
        try {
            library.borrowItem("P001", "B002");
            library.borrowItem("P001", "M001");
            System.out.println("Ahmed now has 3 items");
            library.borrowItem("P001", "D001");   // the 4th, should fail
            System.out.println("Ahmed borrowed the 4th item (unexpected!)");
        } catch (ItemNotFoundException | MemberLimitExceededException | ItemNotAvailableException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n===== Test 4: Item not found =====");
        try {
            library.borrowItem("P001", "X999");
        } catch (ItemNotFoundException | MemberLimitExceededException | ItemNotAvailableException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n===== Test 5: Return an item =====");
        try {
            double fee = library.returnItem("L0");   // the first loan (counter starts at 0)
            System.out.println("Returned. Late fee = " + fee);
            System.out.println("Is Clean Code available again? " + b1.isAvailable());
        } catch (ItemNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n===== Test 6: Return the same loan twice =====");
        try {
            library.returnItem("L0");
        } catch (ItemNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n===== Test 7: Search =====");
        List<LibraryItem> found = library.searchByTitle("CODE");
        for (LibraryItem item : found) {
            System.out.println("Found: " + item.getTitle());
        }

        List<LibraryItem> foundByYear = library.searchByTitle("java", 2018);
        System.out.println("Search 'java' + 2018: " + foundByYear.size() + " result(s)");

        System.out.println("\n===== Test 8: Polymorphism (late fee for 4 days) =====");
        List<LibraryItem> all = List.of(b1, b2, m1, d1);
        for (LibraryItem item : all) {
            System.out.println(item.getTitle() + " -> " + item.calculateLateFee(4));
        }

        System.out.println("\n===== Test 9: displayInfo() for each type =====");
        for (LibraryItem item : all) {
            item.displayInfo();
            System.out.println("---");
        }

        System.out.println("\n===== Test 10: Searching members =====");
        System.out.println("Does Ahmed match 'AHMED'? " + ahmed.matches("AHMED"));
        System.out.println("Does Sara match 'ahmed'? " + sara.matches("ahmed"));
    }
}
