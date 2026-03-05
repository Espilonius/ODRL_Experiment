package css.odrl.experiment.Interfaces.IDal;

import css.odrl.experiment.logic.Classes.User;

import java.util.List;

public interface IUserDal {
    List<User> GetAllUsers();
    User GetUserById(int id);
}
