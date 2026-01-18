package core.resources;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Locale;

public class MainApp {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class)) {

            GreetingService greetingService = context.getBean(GreetingService.class);

            // English (Default)
            greetingService.printGreetings("John", Locale.ENGLISH);

            // French
            greetingService.printGreetings("Jean", Locale.FRENCH);

            // Spanish
            greetingService.printGreetings("Juan", new Locale("es"));
        }
    }
}
