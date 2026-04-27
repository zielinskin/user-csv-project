package zielinskin.usercsv.user;

import zielinskin.common.logic.CrudService;

import java.time.LocalDate;
import java.util.List;

public interface UserService extends CrudService<User, Integer> {
    List<User> getByProfession(String profession);
    List<User> getByDateRange(LocalDate start, LocalDate end);
}
