package zielinskin.usercsv;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.function.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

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
    public Mono<User> getById(@PathVariable("id") Integer id) {
        return service.getById(id);
    }


    @GetMapping("/monoResponse/{id}")
    public Mono<ResponseEntity<User>> getByIdServerResponse(@PathVariable("id") Integer id) {
        return service.getById(id).map(user -> ResponseEntity.ok()
                .body(user));
    }

    @GetMapping("")
    public Flux<User> getAll() {
        return service.getAll();
    }


    @GetMapping("/fluxAll")
    public Flux<ResponseEntity<User>> getAllFlux() {
        return service.getAll().map(ResponseEntity::ok);
    }

    @GetMapping("/fluxBadIdeaAll")
    public Flux<ResponseEntity<User>> getAllFluxBadIdea() {
        return service.getAll().map(user -> {
            if(user.id() % 2 == 0) {
                return ResponseEntity.ok(user);
            } else {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(user);
            }
        });
    }

    @GetMapping("/professions/{profession}")
    public Flux<User> getByProfession(@PathVariable("profession") String profession) {
        return service.getByProfession(profession);
    }

    @GetMapping("/dateCreated/{start}/{end}")
    public Flux<User> getByDateCreatedBetween(@PathVariable("start") LocalDate start, @PathVariable("end") LocalDate end) {
        return service.getByDateRange(start, end);
    }
}