package core.ioc.circular;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@DependsOn("beanB")
public class BeanA {
    private final BeanB beanB;


    @Autowired
    public BeanA(/*@Lazy*/ BeanB beanB) {
        this.beanB = beanB;
    }

    /*
    @Autowired
    public void setBeanB(BeanB beanB) {
        this.beanB = beanB;
    }
     */
    public String greetings() {
        return "Hello";
    }
}
