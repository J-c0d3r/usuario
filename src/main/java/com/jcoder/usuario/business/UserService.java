package com.jcoder.usuario.business;

import com.jcoder.usuario.business.converter.UserConverter;
import com.jcoder.usuario.business.dto.UserDTO;
import com.jcoder.usuario.infrastructure.entity.User;
import com.jcoder.usuario.infrastructure.exceptions.ConflictException;
import com.jcoder.usuario.infrastructure.exceptions.ResourceNotFoundException;
import com.jcoder.usuario.infrastructure.repository.UserRepository;
import com.jcoder.usuario.infrastructure.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserConverter userConverter;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;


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

    public UserDTO updateUserData(String token, UserDTO userDTO) {
        //Aqui busca o email do user através do token p/ tirar a obrigatoriedade do emal
        String email = jwtUtil.extractEmailToken(token.substring(7));

        //criptografou a senha
        userDTO.setSenha(userDTO.getSenha() != null ? passwordEncoder.encode(userDTO.getSenha()) : null);

        //Busca os dados do user no db
        User userEntity = userRepository.findByEmail(email).orElseThrow(
                () -> new ResourceNotFoundException("Email nao localizado"));

        //Mesclou(preparou) os dados que recebeu na requisição DTO(json) com os dados do db
        User user = userConverter.updateUser(userDTO, userEntity);

        //Salvou os dados do user convertidos e dps pegou o retorno e converteu p/ UserDTO
        return userConverter.toUserDTO(userRepository.save(user));
    }


}







