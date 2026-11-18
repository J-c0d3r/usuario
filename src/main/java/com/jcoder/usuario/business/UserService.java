package com.jcoder.usuario.business;

import com.jcoder.usuario.business.converter.UserConverter;
import com.jcoder.usuario.business.dto.UserDTO;
import com.jcoder.usuario.infrastructure.entity.User;
import com.jcoder.usuario.infrastructure.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserConverter userConverter;


    public UserDTO saveUser(UserDTO userDTO) {
        User user = userConverter.toUser(userDTO);
        return userConverter.toUserDTO(userRepository.save(user));
    }


}
