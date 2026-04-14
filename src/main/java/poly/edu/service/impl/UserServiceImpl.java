package poly.edu.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import poly.edu.dao.UserRepository;
import poly.edu.dto.UserDTO;
import poly.edu.entity.User;
import poly.edu.mapper.UserMapper;
import poly.edu.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository dao;

    @Override
    public List<UserDTO> findAll() {
        return dao.findAll().stream()
                .map(UserMapper::toDTO)
                .toList();
    }

    @Override
    public UserDTO findById(String username) {
        return UserMapper.toDTO(
            dao.findById(username).orElse(null)
        );
    }

    @Override
    public UserDTO create(UserDTO dto) {
        User u = UserMapper.toEntity(dto);
        u = dao.save(u);
        return UserMapper.toDTO(u);
    }

    @Override
    public UserDTO update(UserDTO dto) {
        User u = dao.findById(dto.getUsername()).orElse(null);
        if (u == null) return null;

        u.setPassword(dto.getPassword());
        u.setFullname(dto.getFullname());
        u.setEnabled(dto.getEnabled());
        u.setRole(dto.getRole());

        u = dao.save(u);
        return UserMapper.toDTO(u);
    }

    @Override
    public void delete(String username) {
        dao.deleteById(username);
    }
}