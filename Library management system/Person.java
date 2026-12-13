abstract class Person {
    //Variables
    private String id;
    private String name;
    private String email;
    private String phone;

    //Constructor
    public Person(String id,String name,String email,String phone){
        setId(id);
        setName(name);
        setEmail(email);
        setPhone(phone);
    }

    //Abstract methods
    public abstract void displayRole();

    //Normal methods
    public void displayInfo(){
        System.out.println("ID : "+id);
        System.out.println("Name : "+name);
        System.out.println("Email : "+email);
        System.out.println("Phone : "+phone);
    }

    //Setters and Getters
    public void setId(String id){
        if(id == null || id.isBlank()){
            throw new IllegalArgumentException("Invalid ID");
        }
        this.id=id;
    }
    public String getId(){
        return id;
    }

    public void setName(String name){
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("Invalid name");
        }
        this.name=name;
    }
    public String getName(){
        return name;
    }

    public void setEmail(String email){
        if(email == null ||!email.contains("@") || email.isBlank()){
            throw new IllegalArgumentException("Invalid email");
        }
        this.email=email;
    }
    public String getEmail(){
        return email;
    }

    public void setPhone(String phone){
        if (phone == null || phone.isBlank() || ! phone.matches("01\\d{9}")){
            throw new IllegalArgumentException("Invalid Phone number");
        }
        this.phone=phone;
    }
    public String getPhone(){
        return phone;
    }
}
