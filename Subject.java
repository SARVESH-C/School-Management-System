public class Subject{
    String subjectName;
    int subjectId;
    static int counter = 100;

    public Subject(String subjectName, int subjectId){
        this.subjectName = subjectName;
        this.subjectId = counter++;
    }
}
    