import java.util.ArrayList;
public class Teacher extends Person{

    String specialization;
    ArrayList<Subject> subjects;
    
    public Teacher(String name,int age, String specialization){
        super(name, age);
        this.specialization = specialization;
        this.subjects = new ArrayList<>();
    }

    public void assignSubject(Subject subject){
        subjects.add(subject);
    }
    @Override
    public void displayInfo(){

        System.out.println("Teacher Name : " + name);
        System.out.println("Teacher Age : " + age);
        System.out.println("Teacher ID : " + id);
        System.out.println("Teacher Specialization : " + specialization);
    }

}