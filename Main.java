public class Main{
    public static void main(String[] args) {
        Subject math = new Subject("Mathmatics", 101);
        Subject science = new Subject("Science", 102);
    
        Teacher teacher1 = new Teacher("Bhadresh", 35, "Mathematics");
        teacher1.assignSubject(math);
        teacher1.assignSubject(science);
        teacher1.displayInfo();

        Student student1 = new Student("Rohit", 20);
        student1.enrollSubject(math);
        student1.displayInfo();
    }
}