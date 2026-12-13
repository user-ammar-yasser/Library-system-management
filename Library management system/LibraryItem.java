abstract class LibraryItem implements Searchable,Borrowable {
    //Variables
    private String id;
    private String title;
    private int year;
    private boolean available;

    //Constructor
    public LibraryItem(String id,String title,int year){
        setId(id);
        setTitle(title);
        setYear(year);
        this.available=true;
    }

    //Abstract Methods
    public abstract double calculateLateFee(int daysLate);
    public abstract int getLoanPeriodDays();

    //Normal methods
    public void displayInfo(){
        System.out.println("ID : "+id);
        System.out.println("Title : "+title);
        System.out.println("Year : "+year);
        System.out.println("Is it Available (true,false) : "+available);
    }

    //Interface methods
    @Override
    public boolean matches(String keyword){
        if(keyword == null || keyword.isBlank()){
            return false;
        }
        return title.toLowerCase().contains(keyword.toLowerCase());
    }

    @Override
    public void giveBack(){
        this.available=true;
    }

    @Override
    public void borrow() throws ItemNotAvailableException{
        if(!available){
            throw new ItemNotAvailableException("Item "+getTitle()+" not available");
        }
        this.available=false;
    }


    //Getters and Setters
    public void setId(String id){
        if(id == null || id.length() != 4){
            throw new IllegalArgumentException("ID must be 4 characters");
        }
        this.id=id;
    }
    public String getId(){
        return id;
    }

    public void setTitle(String title){
        if (title == null || title.isBlank()){
            throw new IllegalArgumentException("Please enter a valid book title");
        }
        this.title=title;
    }
    public String getTitle(){
        return title;
    }

    public void setYear(int year){
        if (year <= 0){
            throw new IllegalArgumentException("Year must be bigger than 0");
        }
        this.year=year;
    }
    public int getYear(){
        return year;
    }

    public void setAvailable(boolean available){
        this.available=available;
    }
    public boolean isAvailable(){
        return available;
    }

}