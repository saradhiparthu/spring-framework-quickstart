package core.lifecycle.annotations;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SampleService {

    @Value("${app.name}")
    private String appName;

    @PostConstruct
    public void init() {
        System.out.println("App Name: " + appName); // ❌ Might print null or an empty value
    }
}
