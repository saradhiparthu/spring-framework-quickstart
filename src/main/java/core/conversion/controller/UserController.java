package core.conversion.controller;
/*
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/user")
public class UserController {

    @InitBinder
    public void initBinder(WebDataBinder binder) {
        binder.registerCustomEditor(Address.class, new PropertyEditorSupport() {
            @Override
            public void setAsText(String text) {
                String[] parts = text.split(",");
                if (parts.length == 2) {
                    setValue(new Address(parts[0].trim(), parts[1].trim()));
                } else {
                    throw new IllegalArgumentException("Invalid address format. Expected 'Street, City'");
                }
            }
        });
    }

    @PostMapping("/register")
    @ResponseBody
    public String registerUser(@RequestParam String name, @RequestParam("address") Address address) {
        User user = new User();
        user.setName(name);
        user.setAddress(address);

        return "✅ User Registered: " + user.getName() + ", Address: " + user.getAddress();
    }
}
*/