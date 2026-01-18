package core.ioc.circular;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class CircularReferenceSolution {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(BeanConfig.class);
        BeanA bean = context.getBean(BeanA.class);
        System.out.println(bean.greetings());
    }
}
