package css.odrl.experiment.Dtos;

import css.odrl.experiment.logic.Classes.User;
import lombok.Getter;
import lombok.Setter;

public class UserDto {
    @Getter
    public int Id;
    @Getter @Setter
    public String Username;
    @Getter @Setter
    public String Email;

    public UserDto(User user)
    {
        this.Id = user.getId();
        this.Username = user.getUsername();
        this.Email = user.getEmail();
    }
}
