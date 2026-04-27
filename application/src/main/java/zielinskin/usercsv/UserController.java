package zielinskin.usercsv;


import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/users")
class UserController  {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public User getById(@PathVariable("id") Integer id) {
        return service.getById(id);
    }

    @GetMapping("")
    public List<User> getAll() {
        return service.getAll();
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