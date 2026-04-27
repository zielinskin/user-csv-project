package zielinskin.usercsv.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import zielinskin.usercsv.user.UserService;

@Controller
public class UserMVController {
    private final UserService userService;

    public UserMVController(UserService userService) {
        this.userService = userService;
    }

    @RequestMapping("/user")
    public ModelAndView viewPastas(ModelAndView model) {
        model.setViewName("user");
        model.addObject("users", userService.get());
        return model;
    }
}
