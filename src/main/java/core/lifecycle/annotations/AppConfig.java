package core.lifecycle.annotations;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;
import org.yaml.snakeyaml.Yaml;

import java.io.InputStream;
import java.util.Map;
import java.util.Properties;

@Configuration
@ComponentScan(basePackages = "core.lifecycle.annotations")
public class AppConfig {
    @Bean
    public static PropertySourcesPlaceholderConfigurer propertySourcesPlaceholderConfigurer() {
        PropertySourcesPlaceholderConfigurer configurer = new PropertySourcesPlaceholderConfigurer();

        // Load YAML manually
        Yaml yaml = new Yaml();
        try (InputStream input = AppConfig.class.getClassLoader().getResourceAsStream("application.yml")) {
            Map<String, Object> data = yaml.load(input);
            Properties properties = new Properties();
            properties.putAll(flattenMap(data, ""));
            configurer.setProperties(properties);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load YAML file", e);
        }

        return configurer;
    }

    private static Properties flattenMap(Map<String, Object> source, String prefix) {
        Properties properties = new Properties();
        source.forEach((key, value) -> {
            if (value instanceof Map) {
                properties.putAll(flattenMap((Map<String, Object>) value, prefix + key + "."));
            } else {
                properties.put(prefix + key, value.toString());
            }
        });
        return properties;
    }
}
