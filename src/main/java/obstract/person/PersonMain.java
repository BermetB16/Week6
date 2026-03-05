package obstract.person;

public class PersonMain {
    public static void main(String[] args) {

        Person obj = new Teacher();
        obj.setName("Alia");
        obj.sayHello();
        obj.work();


        Person obj1 = new Student();
        obj.setName("Ken");
        obj.sayHello();
        obj1.work();
    }
}
