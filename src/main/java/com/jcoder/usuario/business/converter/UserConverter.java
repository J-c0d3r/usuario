package com.jcoder.usuario.business.converter;

import com.jcoder.usuario.business.dto.AddressDTO;
import com.jcoder.usuario.business.dto.TelephoneDTO;
import com.jcoder.usuario.business.dto.UserDTO;
import com.jcoder.usuario.infrastructure.entity.Address;
import com.jcoder.usuario.infrastructure.entity.Telephone;
import com.jcoder.usuario.infrastructure.entity.User;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserConverter {

    ///  DTO ->>> ENTITY
    ///
    public User toUser(UserDTO userDTO) {

        return User.builder()
                .nome(userDTO.getNome())
                .email(userDTO.getEmail())
                .senha(userDTO.getSenha())
                .enderecos(toAddressList(userDTO.getEnderecos()))
                .telefones(toTelephoneList(userDTO.getTelephoneDTOList()))
                .build();
    }

    public List<Address> toAddressList(List<AddressDTO> addressDTOList) {
        return addressDTOList.stream().map(this::toAddress).toList();
    }

    public Address toAddress(AddressDTO addressDTO) {
        return Address.builder()
                .rua(addressDTO.getRua())
                .numero(addressDTO.getNumero())
                .cidade(addressDTO.getCidade())
                .complemento(addressDTO.getComplemento())
                .cep(addressDTO.getCep())
                .estado(addressDTO.getEstado())
                .build();
    }

    public List<Telephone> toTelephoneList(List<TelephoneDTO> telephoneDTOList) {
        return telephoneDTOList.stream().map(this::toTelephone).toList();
    }

    public Telephone toTelephone(TelephoneDTO telephoneDTO) {
        return Telephone.builder()
                .ddd(telephoneDTO.getDdd())
                .numero(telephoneDTO.getNumero())
                .build();
    }

    public User updateUser(UserDTO userDTO, User userEntity) {
        return User.builder()
                .id(userEntity.getId())
                .nome(userDTO.getNome() != null ? userDTO.getNome() : userEntity.getNome())
                .email(userDTO.getEmail() != null ? userDTO.getEmail() : userEntity.getEmail())
                .senha(userDTO.getSenha() != null ? userDTO.getSenha() : userEntity.getSenha())
                .enderecos(userEntity.getEnderecos())
                .telefones(userEntity.getTelefones())
                .build();
    }


    ///  ENTITY ->>> DTO
    ///
    public UserDTO toUserDTO(User user) {

        return UserDTO.builder()
                .nome(user.getNome())
                .email(user.getEmail())
                .senha(user.getSenha())
                .enderecos(toAddressListDTO(user.getEnderecos()))
                .telephoneDTOList(toTelephoneListDTO(user.getTelefones()))
                .build();
    }

    public List<AddressDTO> toAddressListDTO(List<Address> addressList) {
        return addressList.stream().map(this::toAddressDTO).toList();
    }

    public AddressDTO toAddressDTO(Address address) {
        return AddressDTO.builder()
                .rua(address.getRua())
                .numero(address.getNumero())
                .cidade(address.getCidade())
                .complemento(address.getComplemento())
                .cep(address.getCep())
                .estado(address.getEstado())
                .build();
    }

    public List<TelephoneDTO> toTelephoneListDTO(List<Telephone> telephoneList) {
        return telephoneList.stream().map(this::toTelephoneDTO).toList();
    }

    public TelephoneDTO toTelephoneDTO(Telephone telephone) {
        return TelephoneDTO.builder()
                .ddd(telephone.getDdd())
                .numero(telephone.getNumero())
                .build();
    }
}
