package obstract.person;

public abstract class Person {
   private String name;

    public void sayHello(){
        System.out.println("Hello: "+name);
    }
    public void setName(String name){
        this.name = name;
    }

    public abstract void work();
}
