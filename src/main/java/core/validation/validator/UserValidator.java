package core.validation.validator;

import core.validation.model.User;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import java.util.regex.Pattern;

@Component
public class UserValidator implements Validator {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    @Override
    public boolean supports(Class<?> clazz) {
        return User.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        User user = (User) target;

        // Name validation
        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "name", "name.empty", "Name cannot be empty");

        // Age validation
        if (user.getAge() < 18 || user.getAge() > 60) {
            errors.rejectValue("age", "age.invalid", "Age must be between 18 and 60");
        }

        // Email validation
        if (!EMAIL_PATTERN.matcher(user.getEmail()).matches()) {
            errors.rejectValue("email", "email.invalid", "Invalid email format");
        }
    }
}
