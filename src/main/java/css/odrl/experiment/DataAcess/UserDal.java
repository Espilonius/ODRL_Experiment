package css.odrl.experiment.DataAcess;

import css.odrl.experiment.Interfaces.IDal.IUserDal;
import css.odrl.experiment.logic.Classes.User;

import java.util.ArrayList;
import java.util.List;

public class UserDal implements IUserDal {
    private static final List<User> users = new ArrayList<>();

    static {
        users.add(new User(0, "User0", "Email0@gmail.com", "Password0"));
        users.add(new User(1, "User1", "Email1@gmail.com", "Password1"));
        users.add(new User(2, "User2", "Email2@gmail.com", "Password2"));
    }

    @Override
    public List<User> GetAllUsers() {
        return users;
    }

    @Override
    public User GetUserById(int id) {
        return users.stream()
                .filter(u -> u.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
