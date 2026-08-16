package StudentManagementApp;

public class Student {
    private String name ;
    private String city ;
    private String email ;
    private String phoneNum ;
    private int id ;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }



    public String getEmail() {
        return email;
    }



    public String getPhoneNum() {
        return phoneNum;
    }



    public int getId() {
        return id;
    }





    public  Student(String name, String city, String email, String phoneNum, int id){
      super();
        this.city = city;
        this.email = email;
        this.name = name;
        this.phoneNum = phoneNum;
        this.id = id ;

    }

    public Student(String email, String phoneNum, int id) {
        super();
        this.email = email;
        this.phoneNum = phoneNum;
        this.id = id;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", email='" + email + '\'' +
                ", phoneNum='" + phoneNum + '\'' +
                ", id=" + id +
                '}';
    }
}
