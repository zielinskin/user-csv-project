package zielinskin.usercsv;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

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

    public User getById(Integer id) {
        return USERS.stream()
                .filter(user ->
                        Objects.equals(user.id(), id))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public List<User> getAll() {
        return new ArrayList<>(USERS);
    }

    public List<User> getByProfession(String profession) {
        return USERS.stream()
                .filter(user ->
                        Objects.equals(user.profession(), profession))
                .toList();
    }

    public List<User> getByDateRange(LocalDate start, LocalDate end) {
        return USERS.stream()
                .filter(user ->
                        Optional.ofNullable(user.dateCreated())
                                .map(dateCreated ->
                                        dateCreated.isBefore(end) && dateCreated.isAfter(start))
                                .orElse(false))
                .toList();
    }
}
