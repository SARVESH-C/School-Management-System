public abstract class Person{
    String name;
    int age;
    int id;
    static int counter = 001;
    abstract void displayInfo();
  
  
  
    public Person(String name,int age){
        this.name = name;
        this.age = age;
        this.id = counter++;
    }
}