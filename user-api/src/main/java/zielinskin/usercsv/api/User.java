package zielinskin.usercsv.api;

import java.time.LocalDate;
import java.util.Set;

public record User(Integer id,
                   String firstName,
                   String lastName,
                   String email,
                   String profession,
                   LocalDate dateCreated,
                   String country,
                   String city) {
}
