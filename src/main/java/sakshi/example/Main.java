package sakshi.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import sakshi.example.config.AppConfiguration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        ApplicationContext applicationContext= new AnnotationConfigApplicationContext(AppConfiguration.class);
        Desktop dt=applicationContext.getBean("com1",Desktop.class);
        dt.compile();

        Student student=applicationContext.getBean(Student.class);
//        student.setAge(20);
        System.out.println(student.getAge());
        student.code();


//if we define the scope of bean Desktop as prototype, object will be created each time you get bean.
//        Desktop dt2=applicationContext.getBean("com1", Desktop.class);
//        dt2.compile();
    }
}