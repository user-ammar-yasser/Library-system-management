public class DVD extends LibraryItem{
    //Static variables
    private static final double FEE_PER_DAY=5.0;
    private static final int LOAN_DAYS=3;

    //Variables
    private String director;
    private int durationMinutes;

    //Constructor
    public DVD(String id,String title,int year,String director,int durationMinutes){
        super(id,title,year);
        setDirector(director);
        setDurationMinutes(durationMinutes);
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
        System.out.println("Director : "+director);
        System.out.println("Duration Minutes : "+durationMinutes);
    }

    //Setters and Getters
    public void setDirector(String director){
        if(director == null || director.isBlank()){
            throw new IllegalArgumentException("Invalid director's name");
        }
        this.director=director;
    }
    public String getDirector(){
        return director;
    }

    public void setDurationMinutes(int durationMinutes){
        if(durationMinutes <= 0){
            throw new IllegalArgumentException("Invalid duration minutes");
        }
        this.durationMinutes=durationMinutes;
    }
    public int getDurationMinutes(){
        return durationMinutes;
    }

}
