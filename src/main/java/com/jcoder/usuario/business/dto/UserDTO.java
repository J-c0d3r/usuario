package com.jcoder.usuario.business.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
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
    private List<AddressDTO> enderecos;
    @JsonProperty("telefones")
    private List<TelephoneDTO> telephoneDTOList;

}
