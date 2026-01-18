package core.lifecycle.interfaces;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

@Component
public class DataSource implements InitializingBean, DisposableBean {
    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("🔄 Initializing DataSource - Establishing connection...");
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("❌ Destroying DataSource - Closing connection...");
    }
}
