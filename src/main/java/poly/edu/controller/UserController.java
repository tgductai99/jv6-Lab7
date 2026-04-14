package poly.edu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import poly.edu.dto.UserDTO;
import poly.edu.service.UserService;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    UserService service;

    @GetMapping
    public List<UserDTO> getAll() {
        return service.findAll();
    }

    @GetMapping("/{username}")
    public UserDTO getById(@PathVariable String username) {
        return service.findById(username);
    }

    @PostMapping
    public UserDTO create(@RequestBody UserDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{username}")
    public UserDTO update(@PathVariable String username, @RequestBody UserDTO dto) {
        dto.setUsername(username);
        return service.update(dto);
    }

    @DeleteMapping("/{username}")
    public void delete(@PathVariable String username) {
        service.delete(username);
    }
}