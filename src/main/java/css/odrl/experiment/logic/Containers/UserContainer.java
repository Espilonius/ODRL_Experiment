package css.odrl.experiment.logic.Containers;
import css.odrl.experiment.DataAcess.UserDal;
import css.odrl.experiment.Interfaces.IDal.IUserDal;
import css.odrl.experiment.Interfaces.IService.IUserService;
import css.odrl.experiment.service.ClassService.UserService;
import lombok.Getter;

import java.util.List;

public class UserContainer {

    private static final IUserDal userDal = new UserDal();
    @Getter
    private static final IUserService userService = new UserService(userDal);
}
