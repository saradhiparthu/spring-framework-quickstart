package core.ioc;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Engine {

    private final String type;

    public Engine(@Value("V8 Engine") String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
}
