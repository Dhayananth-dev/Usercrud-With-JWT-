package revolution.login.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserLogin {
  @NotBlank(message = "Email is Mandatory")
  @Email(message = "Email format is wrong")
  private String email;
  @NotBlank(message = "Password is Mandatory")
  private String password;
}
