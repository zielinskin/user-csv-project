package zielinskin.usercsv.user;

import org.mapstruct.Mapper;
import zielinskin.common.logic.BiMapper;
import zielinskin.usercsv.api.User;

@Mapper(componentModel = "spring")
abstract class UserMapper implements BiMapper<User, UserEntity> {

}
