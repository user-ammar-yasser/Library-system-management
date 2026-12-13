public class Book extends LibraryItem{
    //Static variables
    private static final double FEE_PER_DAY=1.0;
    private static final int LOAN_DAYS=14;

    //Variables
    private String author;
    private String isbn;
    private int pages;

    //Constructor
    public Book(String id,String title,int year,String author,String isbn,int pages){
        super(id,title,year);
        setAuthor(author);
        setIsbn(isbn);
        setPages(pages);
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
        System.out.println("Author : "+author);
        System.out.println("Isbn : "+isbn);
        System.out.println("Pages : "+pages);
    }

    //Setters and Getters
    public void setAuthor(String author){
        if (author == null ||author.isBlank()){
            throw new IllegalArgumentException("Invalid author's name");
        }
        this.author=author;
    }
    public String getAuthor(){
        return author;
    }

    public void setIsbn(String isbn){
       if (isbn == null ||isbn.isBlank()){
           throw new IllegalArgumentException("Invalid isbn");
       }
       this.isbn=isbn;
   }
    public String getIsbn(){
        return isbn;
   }

    public void setPages(int pages){
        if(pages <= 0){
            throw new IllegalArgumentException("Book's pages must be bigger than 0");
        }
        this.pages=pages;
   }
    public int getPages(){
        return pages;
   }
}