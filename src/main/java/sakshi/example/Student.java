package sakshi.example;

public class Student {

    private int age;
    private Computer com;

    public Student(){
        System.out.println("Student Object created");
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Computer getCom() {
        return com;
    }

    public void setCom(Computer com) {
        this.com = com;
    }

    public void code(){
        System.out.println("Coding...");
//        without autowire dependency injection
//        Cannot invoke "sakshi.example.Desktop.compile()" because "this.com" is null
// ofcourse you did not create instance of Desktop.
        com.compile();
    }
}
