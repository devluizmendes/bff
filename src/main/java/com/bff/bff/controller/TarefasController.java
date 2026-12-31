package com.bff.bff.controller;

import com.bff.bff.business.TarefaService;
import com.bff.bff.business.dto.in.TarefasDTORequest;
import com.bff.bff.business.dto.out.TarefasDTOResponse;
import com.bff.bff.infrastructure.client.enums.StatusNotificacao;
import com.bff.bff.infrastructure.security.SecurityConfig;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@SecurityRequirement(name = SecurityConfig.SECURITY_SCHEME)
@RestController
@RequestMapping("/tarefas")
@RequiredArgsConstructor
@Tag(name = "Tarefas", description = "Cadastro de taregas")
public class TarefasController {
    private final TarefaService tarefaService;


    @PostMapping
    @Operation(summary = "Salvar tarefas de Usuarios", description = "Cria um nova tarefa")
    @ApiResponse(responseCode = "200", description = "Tarefa salva com sucesso")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<TarefasDTOResponse> gravarTarefas(@RequestBody TarefasDTORequest  dto
                                                    , @RequestHeader(name = "Authorization", required = false) String token ){
        return ResponseEntity.ok(tarefaService.gravarTarefa(token, dto));
    }
    @GetMapping("/eventos")
    @Operation(summary = "Busca tarefas por periodo", description = "busca tarefa por periodo")
    @ApiResponse(responseCode = "200", description = "Tarefas encontradas")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<List<TarefasDTOResponse>> buscaListaDeTarefasPorPeriodo(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataInicial,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataFinal,
            @RequestHeader(name = "Authorization", required = false) String token
            ){
        return  ResponseEntity.ok(tarefaService.buscarTarefasAgendadasPorPeriodo(dataInicial, dataFinal,token));
    }

    @GetMapping
    @Operation(summary = "Busca tarefas por email", description = "busca tarefa por email")
    @ApiResponse(responseCode = "200", description = "Tarefas encontradas")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<List<TarefasDTOResponse>> buscaTarefasPorEmail(
            @RequestHeader(name = "Authorization", required = false) String token ) {
        return ResponseEntity.ok(tarefaService.buscaTarefasPorEmail(token));
    }
    @DeleteMapping
    @Operation(summary = "Deleta tarefas por ID", description = "Deleta tarefas por ID")
    @ApiResponse(responseCode = "200", description = "Tarefas deletada")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<Void> deletaTarefaPorId(@RequestParam("id") String id, @RequestHeader(name = "Authorization", required = false) String token){
        tarefaService.deletaTarefaPorId(id, token);

        return ResponseEntity.ok().build();
    }
    @PatchMapping
    @Operation(summary = "Altera status da tarefa", description = "altera status das tarefas")
    @ApiResponse(responseCode = "200", description = "Tarefas alteradas")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<TarefasDTOResponse> alteraStatusNotificacao(@RequestParam("status") StatusNotificacao status,
                                                                      @RequestParam("id") String id,
                                                                      @RequestHeader("Authorization") String token){
        return ResponseEntity.ok(tarefaService.alteraStatus(status, id, token));
    }
    @PutMapping
    @Operation(summary = "Altera dados da tarefa", description = "altera dados das tarefas")
    @ApiResponse(responseCode = "200", description = "Tarefas alteradas")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<TarefasDTOResponse> updateStatus(@RequestBody TarefasDTORequest dto, @RequestParam("id") String id, @RequestHeader("Authorization") String token){
        return ResponseEntity.ok(tarefaService.updateTarefas(dto, id, token));
    }

}
