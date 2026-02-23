package com.springapp.school.service;

import com.springapp.school.dto.UserDTO;
import java.util.List;
import java.util.Optional;

public interface UserService {
    UserDTO addUser(UserDTO userDTO);
    UserDTO updateUser(Long id, UserDTO userDTO);
    void deleteUser(Long id);
    List<UserDTO> findAllUsers();
    UserDTO findUserById(Long id);
    Optional<UserDTO> findUserByEmail(String email);
}
