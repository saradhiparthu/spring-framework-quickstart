package core.resources;

import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class GreetingService {
    private final MessageSource messageSource;

    public GreetingService(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    public void printGreetings(String name, Locale locale) {
        String greeting = messageSource.getMessage("greeting", new Object[]{name}, locale);
        String farewell = messageSource.getMessage("farewell", new Object[]{name}, locale);

        System.out.println("🌍 Locale: " + locale.getDisplayLanguage());
        System.out.println(greeting);
        System.out.println(farewell);
        System.out.println("---------------------------");
    }
}
