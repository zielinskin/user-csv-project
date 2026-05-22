package zielinskin.usercsv;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.io.InputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
class UserService {
    private static final List<User> USERS = new ArrayList<>();

    public UserService(ImportCsvParser importCsvParser) {
        try(InputStream is = getClass().getResourceAsStream("/users.csv")) {
         USERS.addAll(importCsvParser.parseCsv(new String(is.readAllBytes())));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Mono<User> getById(Integer id) {

        return Mono.just(USERS.stream()
                .filter(user ->
                        Objects.equals(user.id(), id))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND)));
    }

    public Flux<User> getAll() {
        return Flux.fromIterable(USERS);
    }

    public Flux<User> getByProfession(String profession) {
        return Flux.fromStream(USERS.stream()
                .filter(user ->
                        Objects.equals(user.profession(), profession)));
    }

    public Flux<User> getByDateRange(LocalDate start, LocalDate end) {
        return Flux.fromStream(USERS.stream()
                .filter(user ->
                        Optional.ofNullable(user.dateCreated())
                                .map(dateCreated ->
                                        dateCreated.isBefore(end) && dateCreated.isAfter(start))
                                .orElse(false)));
    }
}
