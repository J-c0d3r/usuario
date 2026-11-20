package com.jcoder.usuario.controller;

import com.jcoder.usuario.business.UserService;
import com.jcoder.usuario.business.dto.AddressDTO;
import com.jcoder.usuario.business.dto.TelephoneDTO;
import com.jcoder.usuario.business.dto.UserDTO;
import com.jcoder.usuario.infrastructure.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;


    @PostMapping
    public ResponseEntity<UserDTO> salveUser(@RequestBody UserDTO userDTO) {
        return ResponseEntity.ok(userService.saveUser(userDTO));
    }

    @PostMapping("/login")
    public String login(@RequestBody UserDTO userDTO) {
        Authentication authentication = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(userDTO.getEmail(), userDTO.getSenha())
                );
        return "Bearer " + jwtUtil.generateToken(authentication.getName());
    }

    @GetMapping
    public ResponseEntity<UserDTO> buscaUsuarioPorEmail(@RequestParam("email") String email) {
        return ResponseEntity.ok(userService.buscarUsuarioPorEmail(email));
    }

    @DeleteMapping("/{email}")
    public ResponseEntity<Void> deletarUserPorEmail(@PathVariable String email) {
        userService.deletaUserPorEmail(email);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<UserDTO> updateUserData(@RequestBody UserDTO userDTO, @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(userService.updateUserData(token, userDTO));
    }

    @PutMapping("/endereco")
    public ResponseEntity<AddressDTO> updateAddress(@RequestBody AddressDTO dto, @RequestParam("id") Long id) {
        return ResponseEntity.ok(userService.updateAddress(id, dto));
    }

    @PutMapping("/telefone")
    public ResponseEntity<TelephoneDTO> updateTelephone(@RequestBody TelephoneDTO dto, @RequestParam("id") Long id) {
        return ResponseEntity.ok(userService.updateTelephone(id, dto));
    }

    @PostMapping("/endereco")
    public ResponseEntity<AddressDTO> registerAddress(@RequestBody AddressDTO dto,
                                                      @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(userService.registerAddress(token, dto));
    }

    @PostMapping("/telefone")
    public ResponseEntity<TelephoneDTO> registerTelephone(@RequestBody TelephoneDTO dto,
                                                          @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(userService.registerTelephone(token, dto));
    }

}




