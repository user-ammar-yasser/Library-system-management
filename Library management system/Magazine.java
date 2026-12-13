public class Magazine extends LibraryItem{
    //Static variables
    private static final double FEE_PER_DAY=0.5;
    private static final int LOAN_DAYS=7;

    //Variables
    private int issueNumber;
    private String publisher;

    //Constructor
    public Magazine(String id,String title,int year,int issueNumber,String publisher){
        super(id,title,year);
        setIssueNumber(issueNumber);
        setPublisher(publisher);
    }

    //Implement abstract functions
    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate > 0 ? daysLate*FEE_PER_DAY : 0;
    }

    @Override
    public int getLoanPeriodDays() {
        return LOAN_DAYS;
    }

    //Implement displayInfo function
    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Issue Number : "+issueNumber);
        System.out.println("Publisher : "+publisher);
    }

    //Setters and Getters

    public void setIssueNumber(int issueNumber){
        if(issueNumber <= 0){
            throw new IllegalArgumentException("Issue Number must be bigger than 0");
        }
        this.issueNumber=issueNumber;
    }
    public int getIssueNumber(){
        return issueNumber;
    }

    public void setPublisher(String publisher){
        if(publisher == null || publisher.isBlank()){
            throw new IllegalArgumentException("Invalid publisher's name");
        }
        this.publisher=publisher;
    }
    public String getPublisher(){
        return publisher;
    }
}
