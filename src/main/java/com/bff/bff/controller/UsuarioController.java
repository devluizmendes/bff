    package com.bff.bff.controller;


    import com.bff.bff.business.UsuarioService;
    import com.bff.bff.business.dto.in.EnderecoDTORequest;
    import com.bff.bff.business.dto.in.LoginDTORequest;
    import com.bff.bff.business.dto.in.TelefoneDTORequest;
    import com.bff.bff.business.dto.in.UsuarioDTORequest;
    import com.bff.bff.business.dto.out.EnderecoDTOResponse;
    import com.bff.bff.business.dto.out.TelefoneDTOResponse;
    import com.bff.bff.business.dto.out.UsuarioDTOResponse;
    import io.swagger.v3.oas.annotations.Operation;
    import io.swagger.v3.oas.annotations.responses.ApiResponse;
    import io.swagger.v3.oas.annotations.tags.Tag;
    import lombok.RequiredArgsConstructor;
    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.*;

    @RestController
    @RequestMapping("/usuario")
    @RequiredArgsConstructor
    @Tag(name = "Usuário", description = "Cadastro e login de usuarios")
    public class UsuarioController {
        private final UsuarioService usuarioService;


        @PostMapping
        @Operation(summary = "Salva Usuarios", description = "Cria um novo usuario")
        @ApiResponse(responseCode = "200", description = "Usuario salvo com sucesso")
        @ApiResponse(responseCode = "400", description = "Usuario ja cadastrado")
        @ApiResponse(responseCode = "500", description = "Erro de servidor")
        public ResponseEntity<UsuarioDTOResponse> salvaUsuario(@RequestBody UsuarioDTORequest usuarioDTO){
            return ResponseEntity.ok(usuarioService.salvaUsuario(usuarioDTO));
        }
        @PostMapping("/login")
        @Operation(summary = "Login de Usuarios", description = "Login do usuario")
        @ApiResponse(responseCode = "200", description = "Usuario encontrado")
        @ApiResponse(responseCode = "401", description = "Usuario nao cadastrado")
        @ApiResponse(responseCode = "500", description = "Erro de servidor")
        public String login(@RequestBody LoginDTORequest usuarioDTO){

            return usuarioService.loginUsuario(usuarioDTO);
        }
        @GetMapping
        @Operation(summary = "Buscar de Usuarios por email", description = "Buscar dados do usuario")
        @ApiResponse(responseCode = "200", description = "Usuario salvo com sucesso")
        @ApiResponse(responseCode = "404", description = "Usuario ja cadastrado")
        @ApiResponse(responseCode = "500", description = "Erro de servidor")
        public ResponseEntity<UsuarioDTOResponse> buscaUsuarioPorEmail(@RequestParam("email") String email, @RequestHeader(name = "Authorization", required = false) String token){
            return ResponseEntity.ok(usuarioService.buscarUsuarioPorEmail(email, token));
        }
        @DeleteMapping("/{email}")
        @Operation(summary = "Deleta Usuarios", description = "Deleta um usuario")
        @ApiResponse(responseCode = "200", description = "Usuario deletado com sucesso")
        @ApiResponse(responseCode = "404", description = "Usuario não encontrado")
        @ApiResponse(responseCode = "500", description = "Erro de servidor")
        public ResponseEntity<Void> deletaUsuarioPorEmail(@PathVariable String email,@RequestHeader(name = "Authorization", required = false) String token

    ){
            usuarioService.deletaUsuarioPorEmail(email, token);
            return ResponseEntity.ok().build();
        }
        @PutMapping
        @Operation(summary = "Atualizar dados do Usuarios", description = "Atualiza dados do usuario")
        @ApiResponse(responseCode = "200", description = "Usuario atualizado com sucesso")
        @ApiResponse(responseCode = "404", description = "Usuario não cadastrado")
        @ApiResponse(responseCode = "500", description = "Erro de servidor")
        public ResponseEntity<UsuarioDTOResponse> atulizarDados(@RequestBody UsuarioDTORequest dto, @RequestHeader(name = "Authorization", required = false) String token

    ){
            return ResponseEntity.ok(usuarioService.atualizarDadosUsuario(token, dto));
        }
        @PutMapping("/endereco")
        @Operation(summary = "Atualizar enderço do Usuarios", description = "Atualiza endereço do usuario")
        @ApiResponse(responseCode = "200", description = "Usuario atualizado com sucesso")
        @ApiResponse(responseCode = "404", description = "Usuario não cadastrado")
        @ApiResponse(responseCode = "500", description = "Erro de servidor")
        public ResponseEntity<EnderecoDTOResponse> atualiuzarEndereco(@RequestBody EnderecoDTORequest dto,
                                                                      @RequestParam("id") Long id, @RequestHeader(name = "Authorization", required = false) String token

    ){
            return ResponseEntity.ok(usuarioService.atualizarEndereco(id, dto, token));
        }
        @PutMapping("/telefone")
        @Operation(summary = "Atualizar telefone do Usuarios", description = "Atualiza telefone do usuario")
        @ApiResponse(responseCode = "200", description = "Usuario atualizado com sucesso")
        @ApiResponse(responseCode = "404", description = "Usuario não cadastrado")
        @ApiResponse(responseCode = "500", description = "Erro de servidor")
        public ResponseEntity<TelefoneDTOResponse> atualiuzarTelefone(@RequestBody TelefoneDTORequest dto,
                                                                      @RequestParam("id") Long id, @RequestHeader(name = "Authorization", required = false) String token ){
            return ResponseEntity.ok(usuarioService.atualizarTelefone(id, dto, token));
        }
        @PostMapping("/endereco")
        @Operation(summary = "Salva endereço do Usuarios", description = "Salva endereço do usuario")
        @ApiResponse(responseCode = "200", description = "Usuario atualizado com sucesso")
        @ApiResponse(responseCode = "404", description = "Usuario não cadastrado")
        @ApiResponse(responseCode = "500", description = "Erro de servidor")
        public ResponseEntity<EnderecoDTOResponse> cadastraEndereco(@RequestBody EnderecoDTORequest dto, @RequestHeader(name = "Authorization", required = false) String token){
            return ResponseEntity.ok(usuarioService.cadastraEndereco(token, dto));
        }
        @PostMapping("/telefone")
        @Operation(summary = "Salva telefone do Usuarios", description = "Salva telefone do usuario")
        @ApiResponse(responseCode = "200", description = "Usuario atualizado com sucesso")
        @ApiResponse(responseCode = "404", description = "Usuario não cadastrado")
        @ApiResponse(responseCode = "500", description = "Erro de servidor")
        public ResponseEntity<TelefoneDTOResponse> cadastraTelefone(@RequestBody TelefoneDTORequest dto, @RequestHeader(name = "Authorization", required = false) String token

    ){
            return ResponseEntity.ok(usuarioService.cadastraTelefone(token, dto));
        }
    }
