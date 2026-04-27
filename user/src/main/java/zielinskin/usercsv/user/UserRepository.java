package zielinskin.usercsv.user;

import org.springframework.data.repository.CrudRepository;

import java.time.LocalDate;
import java.util.List;

interface UserRepository extends CrudRepository<UserEntity, Integer> {
    List<UserEntity> findAll();
    List<UserEntity> findByProfession(String profession);
    List<UserEntity> findByDateCreatedBetween(LocalDate start, LocalDate end);
}