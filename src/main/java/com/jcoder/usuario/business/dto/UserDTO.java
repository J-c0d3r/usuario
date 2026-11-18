package com.jcoder.usuario.business.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDTO {

    private String nome;
    private String email;
    private String senha;
    private List<AddressDTO> addressDTOList;
    private List<TelephoneDTO> telephoneDTOList;



}
