package interface1.example;

public class MedicalStudents extends Student{
    public MedicalStudents(String name) {
        super(name);
    }

    @Override
    public void study() {
        System.out.println("Study biology");
    }
}
