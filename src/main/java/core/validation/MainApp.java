package core.validation;
import core.validation.config.AppConfig;
import core.validation.model.User;
import core.validation.service.UserService;
import core.validation.validator.UserValidator;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.Errors;

public class MainApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        UserService userService = context.getBean(UserService.class);
        UserValidator userValidator = context.getBean(UserValidator.class);

        // Valid User
        User validUser = new User();
        validUser.setName("John Doe");
        validUser.setAge(30);
        validUser.setEmail("john.doe@example.com");

        Errors validErrors = new BeanPropertyBindingResult(validUser, "validUser");
        userValidator.validate(validUser, validErrors);

        if (validErrors.hasErrors()) {
            validErrors.getAllErrors().forEach(error -> System.out.println("❌ " + error.getDefaultMessage()));
        } else {
            userService.registerUser(validUser);
        }

        // Invalid User
        User invalidUser = new User();
        invalidUser.setName("");
        invalidUser.setAge(15);
        invalidUser.setEmail("invalid-email");

        Errors invalidErrors = new BeanPropertyBindingResult(invalidUser, "invalidUser");
        userValidator.validate(invalidUser, invalidErrors);

        if (invalidErrors.hasErrors()) {
            invalidErrors.getAllErrors().forEach(error -> System.out.println("❌ " + error.getDefaultMessage()));
        } else {
            userService.registerUser(invalidUser);
        }

        context.close();
    }
}

