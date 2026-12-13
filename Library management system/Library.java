import java.util.*;

public class Library {
    //Variables
    private final List<LibraryItem> items=new ArrayList<>();
    private final List<Member> members=new ArrayList<>();
    private final List<Loan>loans=new ArrayList<>();
    private static int loanCounter = 0;

    //Methods
    public void addItem(LibraryItem item){
        if(item == null){
            throw new IllegalArgumentException("Item can't be null");
        }
        for(LibraryItem existing : items){
            if (existing.getId().equals(item.getId())){
                throw new IllegalArgumentException("Item with this ID already exists");
            }
        }
        items.add(item);
    }

    public void registerMember(Member member){
        if(member == null){
            throw new IllegalArgumentException("member can't be null");
        }
        for(Member existing : members){
            if(existing.getId().equals(member.getId())){
                throw new IllegalArgumentException("member with this ID already exists");
            }
        }
        members.add(member);
    }

    public LibraryItem findItemById(String id) throws ItemNotFoundException
    {
        if(id == null || id.isBlank()){
            throw new IllegalArgumentException("Invalid ID");
        }
        for(LibraryItem existing : items){
            if(existing.getId().equals(id)){
                return existing;
            }
        }
        throw new ItemNotFoundException("Item not found "+id);
    }

    public Member findMemberById(String id) throws ItemNotFoundException
    {

        if(id == null || id.isBlank()){
            throw new IllegalArgumentException("Invalid ID");
        }
        for(Member existing : members){
            if(existing.getId().equals(id)){
                return existing;
            }
        }
        throw new ItemNotFoundException("Item not found: " + id);
    }

    public Loan findLoanById(String id) throws ItemNotFoundException
    {
        if(id == null || id.isBlank()){
            throw new IllegalArgumentException("Invalid ID");
        }
        for(Loan existing : loans){
            if(existing.getLoanId().equals(id)){
                return existing;
            }
        }
        throw new ItemNotFoundException("Item not found "+id);
    }

    public void borrowItem(String memberId,String itemID)
            throws ItemNotFoundException,
            MemberLimitExceededException,
            ItemNotAvailableException
    {
        Member member=findMemberById(memberId);
        LibraryItem item=findItemById(itemID);

        if(!member.canBorrow()){
            throw new MemberLimitExceededException("Member limit exceeded");
        }

        item.borrow();
        member.addBorrowedItem(item);

        Loan loan =new Loan("L"+loanCounter++,item,member);
        loans.add(loan);

    }

    public double returnItem(String loanId)
            throws ItemNotFoundException
    {
        Loan loan = findLoanById(loanId);
        loan.returnItem();
        loan.getItem().giveBack();
        loan.getMember().removeBorrowedItem(loan.getItem());
        return loan.getFeeAmount();
    }

    public List<LibraryItem> searchByTitle(String keyword){
        List<LibraryItem>result=new ArrayList<>();
        for(LibraryItem item : items){
            if(item.matches(keyword)){
                result.add(item);
            }
        }
        return result;
    }

    public List<LibraryItem> searchByTitle(String keyword,int year){
        List<LibraryItem>result=new ArrayList<>();
        for(LibraryItem item : items){
            if(item.matches(keyword) && item.getYear() == year){
                result.add(item);
            }
        }
        return result;
    }
}
