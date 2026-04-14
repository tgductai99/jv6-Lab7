package poly.edu.service;

import java.util.List;
import poly.edu.dto.UserDTO;

public interface UserService {
    List<UserDTO> findAll();
    UserDTO findById(String username);
    UserDTO create(UserDTO dto);
    UserDTO update(UserDTO dto);
    void delete(String username);
}