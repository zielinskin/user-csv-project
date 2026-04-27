package zielinskin.usercsv.user;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import zielinskin.common.web.AbstractCrudController;
import zielinskin.usercsv.api.User;
import zielinskin.usercsv.api.UserService;

import java.util.List;

@RestController
@RequestMapping("/users")
class UserController extends AbstractCrudController<User, Integer, UserService> {
    public UserController(UserService service) {
        super(service);
    }

    @GetMapping("/professions/{profession}")
    public List<User> getByProfession(@PathVariable String profession) {

    }
}