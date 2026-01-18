package core.validation.service;
import core.validation.model.User;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    public void registerUser(User user) {
        System.out.println("✅ User Registered Successfully: " + user.getName());
    }
}
