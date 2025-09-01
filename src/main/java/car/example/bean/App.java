package car.example.bean;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {

        ApplicationContext context
                = new ClassPathXmlApplicationContext("applicationBeanContext.xml");

        //this is for using the MyBean class
        MyBean myBean = (MyBean) context.getBean("myBean");
        System.out.println(myBean);

        //now i need to get the bean for Employee class.

        Employee employee=(Employee) context.getBean("Employee");
        System.out.println(employee);
    }
}
