package zielinskin.usercsv.dataimport;

import org.junit.jupiter.api.Test;
import zielinskin.usercsv.user.User;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ImportCsvParserTest {
    private static final String CSV = """
            id,firstname,lastname,email,profession,dateCreated,country,city\r
            100,Andree,Flita,Andree.Flita@gmail.com,worker,2020-08-31,Wallis and Futuna,Nanjing\r
            101,Di,Lauraine,Di.Lauraine@gmail.com,developer,2021-03-20,"Virgin Islands, British",Chennai""";


    private final ImportCsvParser target = new ImportCsvParser();

    @Test
    void parseCsv() {
        List<User> users = target.parseCsv(CSV);

        assertEquals(2, users.size());
        assertEquals("Andree", users.getFirst().firstName());
        assertEquals("Flita", users.getFirst().lastName());
        assertEquals("Andree.Flita@gmail.com", users.getFirst().email());
        assertEquals("worker", users.getFirst().profession());
        assertEquals(LocalDate.parse("2020-08-31"), users.getFirst().dateCreated());
        assertEquals("Wallis and Futuna", users.getFirst().country());
        assertEquals("Nanjing", users.getFirst().city());
    }
}