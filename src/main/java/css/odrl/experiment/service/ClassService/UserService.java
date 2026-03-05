package css.odrl.experiment.service.ClassService;

import css.odrl.experiment.Dtos.UserDto;
import css.odrl.experiment.Interfaces.IDal.IUserDal;
import css.odrl.experiment.Interfaces.IService.IUserService;
import css.odrl.experiment.logic.Classes.User;

import java.util.List;
import java.util.stream.Collectors;

public class UserService implements IUserService {
    private final IUserDal userDal;

    public UserService(IUserDal userDal)
    {
        this.userDal = userDal;
    }

    @Override
    public List<UserDto> GetAllUsers() {
        return userDal.GetAllUsers().stream()
                .map(UserDto::new)
                .collect(Collectors.toList());
    }

    @Override
    public UserDto GetUserById(int id) {
        User user = userDal.GetUserById(id);
        return user != null ? new UserDto(user) : null;
    }
}
