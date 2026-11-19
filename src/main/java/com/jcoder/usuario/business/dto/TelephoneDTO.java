package com.jcoder.usuario.business.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TelephoneDTO {

    private Long id;
    private String numero;
    private String ddd;

}
