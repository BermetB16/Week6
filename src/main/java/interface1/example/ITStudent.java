package interface1.example;

public class ITStudent extends Student{
    public ITStudent(String name) {
        super(name);
    }

    @Override
  public void study() {
        System.out.println("Java programming");
    }
}
