package core.ioc;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "core.ioc")
public class AppConfig {
    /*
    @Bean
    Engine engine() {
        return new Engine("V8 Engine");
    }

    @Bean
    Car car() {
        return new Car(engine());
    }
    */
}
