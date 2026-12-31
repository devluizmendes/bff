package com.bff.bff.infrastructure.client;


import com.bff.bff.business.dto.in.EnderecoDTORequest;
import com.bff.bff.business.dto.in.LoginDTORequest;
import com.bff.bff.business.dto.in.TelefoneDTORequest;
import com.bff.bff.business.dto.in.UsuarioDTORequest;
import com.bff.bff.business.dto.out.EnderecoDTOResponse;
import com.bff.bff.business.dto.out.TelefoneDTOResponse;
import com.bff.bff.business.dto.out.UsuarioDTOResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "usuario", url = "${usuario.url}")
public interface UsuarioClient {

    @GetMapping
    UsuarioDTOResponse buscaUsuarioPorEmail(@RequestParam("email") String email,
                                            @RequestHeader("Authorization") String token);


    @PostMapping
    public UsuarioDTOResponse salvaUsuario(@RequestBody UsuarioDTORequest usuarioDTO);

    @PostMapping("/login")
    String login(@RequestBody LoginDTORequest usuarioDTO);

    @DeleteMapping("/{email}")
    void deletaUsuarioPorEmail(@PathVariable String email,
                               @RequestHeader("Authorization") String token);

    @PutMapping
    UsuarioDTOResponse atulizarDados(@RequestBody UsuarioDTORequest dto,
                                     @RequestHeader("Authorization") String token);

    @PutMapping("/endereco")
    EnderecoDTOResponse atualiuzarEndereco(@RequestBody EnderecoDTORequest dto,
                                           @RequestParam("id") Long id,
                                           @RequestHeader("Authorization")
                                    String token);

    @PutMapping("/telefone")
    TelefoneDTOResponse atualiuzarTelefone(@RequestBody TelefoneDTORequest dto,
                                           @RequestParam("id") Long id,
                                           @RequestHeader("Authorization")
                                   String token);

    @PostMapping("/endereco")
    EnderecoDTOResponse cadastraEndereco(@RequestBody EnderecoDTORequest dto,
                                         @RequestHeader("Authorization")
                                 String token);

    @PostMapping("/telefone")
    TelefoneDTOResponse cadastraTelefone(@RequestBody TelefoneDTORequest dto,
                                         @RequestHeader("Authorization")
                                 String token);
    }



