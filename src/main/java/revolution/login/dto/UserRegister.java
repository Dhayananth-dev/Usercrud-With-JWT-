package revolution.login.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRegister {
    @NotBlank(message = "Name is Mandatory")
    private String name;
    @NotBlank(message = "Email is Mandatory")
    @Email(message = "Email format is wrong")
    private String email;
    @NotBlank(message = "Password is Mandatory")
    @Size(min = 8, max = 27, message = "Password must be 8 character or above")
    private String password;
}
