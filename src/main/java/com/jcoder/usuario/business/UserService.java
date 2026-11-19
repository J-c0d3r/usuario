package com.jcoder.usuario.business;

import com.jcoder.usuario.business.converter.UserConverter;
import com.jcoder.usuario.business.dto.UserDTO;
import com.jcoder.usuario.infrastructure.entity.User;
import com.jcoder.usuario.infrastructure.exceptions.ConflictException;
import com.jcoder.usuario.infrastructure.exceptions.ResourceNotFoundException;
import com.jcoder.usuario.infrastructure.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserConverter userConverter;
    private final PasswordEncoder passwordEncoder;


    public UserDTO saveUser(UserDTO userDTO) {
        emailExist(userDTO.getEmail());
        userDTO.setSenha(passwordEncoder.encode(userDTO.getSenha()));
        User user = userConverter.toUser(userDTO);
        return userConverter.toUserDTO(userRepository.save(user));
    }

    public void emailExist(String email) {
        try {
            boolean exist = verifyemailExist(email);
            if (exist) {
                throw new ConflictException("Email já cadastrado" + email);
            }
        } catch (ConflictException e) {
            throw new ConflictException("Email ja cadastrado", e.getCause());
        }
    }

    public boolean verifyemailExist(String email) {
        return userRepository.existsByEmail(email);
    }

    public User buscarUsuarioPorEmail(String email) {
        return userRepository.findByEmail(email).orElseThrow(
                () -> new ResourceNotFoundException("Email não encontrado " + email));
    }

    public void deletaUserPorEmail(String email) {
        userRepository.deleteByEmail(email);
    }

}
