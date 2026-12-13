public class Librarian extends Person{
    //Variables
    private String employeeId;
    private double salary;

    //Constructor
    public Librarian(
            String id, String name, String email, String phone,
            String employeeId,double salary
    ) {
        super(id, name, email, phone);
        setEmployeeId(employeeId);
        setSalary(salary);
    }

    //Implement abstract function
    @Override
    public void displayRole() {
        System.out.println("Librarian : "+getName());
    }

    //Implement displayInfo function
    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Employee ID : "+employeeId);
        System.out.println("Salary : "+salary);
    }

    //Setters and Getters
    public void setEmployeeId(String employeeId){
        if(employeeId == null || employeeId.isBlank()){
            throw new IllegalArgumentException("Invalid employee id");
        }
        this.employeeId=employeeId;
    }
    public String getEmployeeId(){
        return employeeId;
    }

    public void setSalary(double salary){
        if(Double.isNaN(salary) || salary <= 0){
            throw new IllegalArgumentException("Invalid salary");
        }
        this.salary=salary;
    }
    public double getSalary(){
        return salary;
    }
}
