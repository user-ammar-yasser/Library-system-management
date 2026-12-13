import java.time.LocalDate;
import java.util.*;

public class Member extends Person implements Searchable{
    //Variables
    private final LocalDate memberShipDate=LocalDate.now();
    private final List<LibraryItem> borrowedItems=new ArrayList<>();
    private final MembershipType membershipType;

    //Constructor
    public Member(
            String id, String name, String email, String phone,
            MembershipType membershipType
    ) {
        super(id, name, email, phone);
        if(membershipType == null){
            throw new IllegalArgumentException("Membership type can't be null");
        }
        this.membershipType=membershipType;
    }

    //Implement abstract functions
    @Override
    public void displayRole() {
        System.out.println("Member : "+getName());
    }

    //Implement displayInfo function
    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Membership Date : "+memberShipDate);
        System.out.println("Borrowed Items : "+borrowedItems.size());
        System.out.println("Max Items : "+membershipType.getMaxItems());
        System.out.println("Membership Type : " + membershipType);
    }

    //Implement interface method
    @Override
    public boolean matches(String keyword){
        if(keyword == null || keyword.isBlank()){
            return false;
        }
        keyword=keyword.toLowerCase();
        return getName().toLowerCase().contains(keyword) || getEmail().toLowerCase().contains(keyword);
    }

    //Normal function
    public boolean canBorrow(){
        return borrowedItems.size() < membershipType.getMaxItems();
    }

    public void addBorrowedItem(LibraryItem item)
            throws MemberLimitExceededException
    {
        if (item == null){
            throw new IllegalArgumentException("Item can't be null");
        }
        if(!canBorrow()){
            throw new MemberLimitExceededException("Member has reached the maximum number of items");
        }
        borrowedItems.add(item);
    }

    public void removeBorrowedItem(LibraryItem item){
        if(!borrowedItems.contains(item)){
            throw new IllegalArgumentException("This item is not borrowed by this member");
        }
        borrowedItems.remove(item);
    }

    //Getter
    public List<LibraryItem> getBorrowedItems(){
        return Collections.unmodifiableList(borrowedItems);
    }

}
