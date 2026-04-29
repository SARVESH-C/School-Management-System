import java.util.ArrayList;
public class Student extends Person{
    ArrayList<Subject> subjects;

    public Student(String name, int age){
        super(name, age);
        this.subjects = new ArrayList<>();  
    }

    public void enrollSubject(Subject subject){
        subjects.add(subject);
    }
    @Override
    public void displayInfo(){
        System.out.println("Student Name : " + name);
        System.out.println("Student Age : " + age);
        System.out.println("Student ID : " + id);
    }
}