package zielinskin.usercsv.dataimport;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
class UserImportController {
    private final ImportService importService;

    public UserImportController(ImportService importService) {
        this.importService = importService;
    }

    @PostMapping(path = "/users/import-data", consumes = "application/octet-stream")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void importData(@RequestBody byte[] csv) {
        try {
            String content = new String(csv);
            importService.importUsers(content);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
