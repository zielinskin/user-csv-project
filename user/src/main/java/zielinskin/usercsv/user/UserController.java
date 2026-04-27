package zielinskin.usercsv.user;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import zielinskin.common.web.AbstractCrudController;
import zielinskin.usercsv.api.User;
import zielinskin.usercsv.api.UserService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/users")
class UserController extends AbstractCrudController<User, Integer, UserService> {
    public UserController(UserService service) {
        super(service);
    }

    @GetMapping("/professions/{profession}")
    public List<User> getByProfession(@PathVariable("profession") String profession) {
        return service.getByProfession(profession);
    }

    @GetMapping("/dateCreated/{start}/{end}")
    public List<User> getByDateCreatedBetween(@PathVariable("start") LocalDate start, @PathVariable("end") LocalDate end) {
        return service.getByDateRange(start, end);
    }
}