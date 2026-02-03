package sakshi.example.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import sakshi.example.Computer;
import sakshi.example.Desktop;
import sakshi.example.Laptop;
import sakshi.example.Student;

@Configuration
public class AppConfiguration {


//    @Bean(name = {"com1", "com2"}) //this is how you can give multiple names to bean
    @Bean (name="com1")
    @Primary
//    @Scope("prototype") //default is singleton
    public Desktop desktop(){
//        by default the method name is the bean name however you can give bean names in bean attribute as well
        return new Desktop(); // managed by spring
    }

    @Bean
    public Student student(@Qualifier("laptop") Computer com){
        Student obj=new Student();
        obj.setAge(25);
//        obj.setCom(desktop()); //tightly coupled, what if we want to have laptop
        obj.setCom(com);
        return obj;
//        return new Student();
    }

//    at this point we have two beans of type Computer (desktop and laptop),
//    so when injecting the Computer dependency in the Student bean, the spring will get confused, which one to inject and will throw error
// No qualifying bean of type 'sakshi.example.Computer' available: expected single matching bean but found 2
//you can either use @Qualifier or @Primary to decide which bean you want to choose

//    @Primary
    @Bean
    public Laptop laptop(){
        return new Laptop();
    }
}
