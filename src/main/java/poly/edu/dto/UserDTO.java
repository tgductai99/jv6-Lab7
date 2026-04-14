package poly.edu.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {

    private String username;
    private String password;
    private String fullname;
    private Boolean enabled;
    private String role;
}