package zielinskin.usercsv.user;

import org.springframework.stereotype.Service;
import zielinskin.common.logic.AbstractCrudService;
import zielinskin.common.logic.BiMapper;
import zielinskin.usercsv.api.User;
import zielinskin.usercsv.api.UserService;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
class UserServiceImpl extends AbstractCrudService<UserEntity, User, Integer, UserRepository> implements UserService {
    public UserServiceImpl(UserRepository repository,
                           BiMapper<User, UserEntity> mapper) {
        super(repository, mapper);
    }

    @Override
    public List<User> getByProfession(String profession) {
        return repository.findByProfession(profession).stream()
                .map(mapper::mapToView)
                .collect(Collectors.toList());
    }

    @Override
    public List<User> getByDateRange(LocalDate start, LocalDate end) {
        return repository.findByDateCreatedBetween(start, end).stream()
                .map(mapper::mapToView)
                .collect(Collectors.toList());
    }
}
