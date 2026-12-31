package com.bff.bff.business;

import com.bff.bff.business.dto.in.EnderecoDTORequest;
import com.bff.bff.business.dto.in.LoginDTORequest;
import com.bff.bff.business.dto.in.TelefoneDTORequest;
import com.bff.bff.business.dto.in.UsuarioDTORequest;
import com.bff.bff.business.dto.out.EnderecoDTOResponse;
import com.bff.bff.business.dto.out.TelefoneDTOResponse;
import com.bff.bff.business.dto.out.UsuarioDTOResponse;
import com.bff.bff.infrastructure.client.UsuarioClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {
    private final UsuarioClient usuarioClient;


    public UsuarioDTOResponse salvaUsuario(UsuarioDTORequest usuarioDTO){
        return usuarioClient.salvaUsuario(usuarioDTO);
    }
    public String loginUsuario(LoginDTORequest dto){
        return usuarioClient.login(dto);
    }

    public UsuarioDTOResponse buscarUsuarioPorEmail(String email, String token){
       return usuarioClient.buscaUsuarioPorEmail(email, token);
    }

    public void deletaUsuarioPorEmail(String email, String token){
        usuarioClient.deletaUsuarioPorEmail(email, token);
    }

    public UsuarioDTOResponse atualizarDadosUsuario(String token, UsuarioDTORequest dto){
        return usuarioClient.atulizarDados(dto, token);
    }
    public EnderecoDTOResponse atualizarEndereco(Long idEndereco, EnderecoDTORequest enderecoDto, String token){
        return usuarioClient.atualiuzarEndereco(enderecoDto, idEndereco, token);
    }
    public TelefoneDTOResponse atualizarTelefone(Long idTelefone, TelefoneDTORequest telefoneDTO, String token){
        return usuarioClient.atualiuzarTelefone(telefoneDTO, idTelefone,  token);
    }
    public EnderecoDTOResponse cadastraEndereco(String token, EnderecoDTORequest dto){
        return usuarioClient.cadastraEndereco(dto, token);
    }
    public TelefoneDTOResponse cadastraTelefone(String token, TelefoneDTORequest dto){
        return usuarioClient.cadastraTelefone(dto, token);
    }
}
