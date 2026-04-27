package zielinskin.usercsv.dataimport;

import org.springframework.stereotype.Component;
import zielinskin.usercsv.api.User;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

@Component
class ImportCsvParser {
    private final static DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public List<User> parseCsv(String csv) {
        List<String> lines = Arrays.asList(csv.split("\r\n"));
        return lines.stream()
                .skip(1)
                .map(line ->
                        line.split(","))
                .map(this::mapToUser)
                .toList();
    }

    private User mapToUser(String[] inputs) {
        return new User(Integer.parseInt(inputs[0]),
                inputs[1],
                inputs[2],
                inputs[3],
                inputs[4],
                LocalDate.parse(inputs[5], DATE_TIME_FORMATTER),
                inputs[6],
                inputs[7]);
    }
}
