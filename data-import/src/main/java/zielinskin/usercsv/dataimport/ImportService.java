package zielinskin.usercsv.dataimport;


import org.springframework.stereotype.Service;
import zielinskin.usercsv.user.User;
import zielinskin.usercsv.user.UserService;

import java.util.List;

@Service
class ImportService {
    private final UserService userService;
    private final ImportCsvParser importCsvParser;

    public ImportService(UserService userService, ImportCsvParser importCsvParser) {
        this.userService = userService;
        this.importCsvParser = importCsvParser;
    }

    public void importUsers(String csv) {
        List<User> users = importCsvParser.parseCsv(csv);
        userService.save(users);
    }
}
