import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Loan implements Payable{
    //Variables
    private String loanId;
    private LibraryItem item;
    private Member member;
    private final LocalDate loanDate=LocalDate.now();
    private final LocalDate dueDate;
    private LocalDate returnDate=null;

    //Constructor
    public Loan(String loanId,LibraryItem item,Member member){
        setLoanId(loanId);
        setItem(item);
        setMember(member);
        dueDate=loanDate.plusDays(item.getLoanPeriodDays());
    }

    //Methods
    public boolean isOverdue(){
        return returnDate==null?LocalDate.now().isAfter(dueDate):returnDate.isAfter(dueDate);
    }

    public int getDaysLate(){
        LocalDate end =(returnDate != null)? returnDate:LocalDate.now();
        return Math.max(0,Math.toIntExact(ChronoUnit.DAYS.between(dueDate,end)));
    }

    public void returnItem(){
        if(returnDate != null){
            throw new IllegalArgumentException("Item has already been returned");
        }
        returnDate=LocalDate.now();
    }

    //Interface function
    @Override
    public double getFeeAmount() {
        return item.calculateLateFee(getDaysLate());
    }

    //Getters and Setters
    public void setLoanId(String loanId){
        if(loanId == null || loanId.isBlank()){
            throw new IllegalArgumentException("Invalid loan id");
        }
        this.loanId=loanId;
    }
    public String getLoanId(){
        return loanId;
    }

    public void setItem(LibraryItem item){
        if(item == null){
            throw new IllegalArgumentException("Item can't be null");
        }
        this.item=item;
    }
    public LibraryItem getItem(){
        return item;
    }

    public void setMember(Member member){
        if(member == null){
            throw new IllegalArgumentException("member can't be null");
        }
        this.member=member;
    }
    public Member getMember(){
        return member;
    }

    public LocalDate getLoanDate(){
        return loanDate;
    }
    public LocalDate getDueDate(){return dueDate; }
    public LocalDate getReturnDate(){return returnDate; }
}
