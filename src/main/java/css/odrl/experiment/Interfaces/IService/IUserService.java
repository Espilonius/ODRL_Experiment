package css.odrl.experiment.Interfaces.IService;

import css.odrl.experiment.Dtos.UserDto;
import java.util.List;

public interface IUserService {
    List<UserDto> GetAllUsers();
    UserDto GetUserById(int id);
}
