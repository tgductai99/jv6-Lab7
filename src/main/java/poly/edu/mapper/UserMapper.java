package poly.edu.mapper;

import poly.edu.dto.UserDTO;
import poly.edu.entity.User;

public class UserMapper {

    public static UserDTO toDTO(User u) {
        if (u == null) return null;

        return new UserDTO(
            u.getUsername(),
            u.getPassword(),
            u.getFullname(),
            u.getEnabled(),
            u.getRole()
        );
    }

    public static User toEntity(UserDTO dto) {
        if (dto == null) return null;

        return new User(
            dto.getUsername(),
            dto.getPassword(),
            dto.getFullname(),
            dto.getEnabled(),
            dto.getRole()
        );
    }
}