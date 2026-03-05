package interface1.example;

abstract public class Student {
    private String name;

    public Student(String name) {
        this.name = name;
    }

    void attendClass(){
        System.out.println("Take your class");
    }
    abstract public void study();
}
