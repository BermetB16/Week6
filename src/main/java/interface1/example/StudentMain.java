package interface1.example;

public class StudentMain {
    public static void main(String[] args) {
        Student programmer = new ITStudent("Bro");
        programmer.attendClass();
        programmer.study();

        Student medstudent = new MedicalStudents("Britni");
        medstudent.attendClass();
        medstudent.study();

    }
}
