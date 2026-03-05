package css.odrl.experiment.logic.Classes;

import lombok.Setter;
import lombok.Getter;

public class User {
    @Getter
    private int Id;
    @Getter @Setter
    private String Username;
    @Getter @Setter
    private String Email;
    @Getter
    private String Password;

    public User(int id, String username, String email, String password)
    {
        this.Id = id;
        this.Username = username;
        this.Email = email;
        this.Password = password;
    }
}
