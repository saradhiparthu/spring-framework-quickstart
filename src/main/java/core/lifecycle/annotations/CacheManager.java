package core.lifecycle.annotations;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class CacheManager {
    @PostConstruct
    public void initialize() {
        System.out.println("🔄 CacheManager Initialized - Loading cache data...");
    }

    @PreDestroy
    public void cleanup() {
        System.out.println("❌ CacheManager Destroyed - Clearing cache data...");
    }
}
