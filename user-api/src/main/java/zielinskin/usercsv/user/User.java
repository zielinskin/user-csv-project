package zielinskin.usercsv.user;

import java.time.LocalDate;

public record User(Integer id,
                   String firstName,
                   String lastName,
                   String email,
                   String profession,
                   LocalDate dateCreated,
                   String country,
                   String city) {
}
