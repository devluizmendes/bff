package com.bff.bff.infrastructure.client;


import com.bff.bff.business.dto.in.TarefasDTORequest;
import com.bff.bff.business.dto.out.TarefasDTOResponse;
import com.bff.bff.infrastructure.client.enums.StatusNotificacao;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@FeignClient(name = "tarefas", url = "${tarefas.url}")
public interface TarefasClient {

    @PostMapping
    TarefasDTOResponse gravarTarefas(@RequestBody TarefasDTORequest dto
            , @RequestHeader("Authorization") String token

);

    @GetMapping("/eventos")
    List<TarefasDTOResponse> buscaListaDeTarefasPorPeriodo(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataInicial,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataFinal
            , @RequestHeader("Authorization") String token

);

    @GetMapping
    List<TarefasDTOResponse> buscaTarefasPorEmail(
            @RequestHeader("Authorization") String token

);

    @DeleteMapping
    void deletaTarefaPorId(@RequestParam("id") String id, @RequestHeader("Authorization") String token

);

    @PatchMapping
    TarefasDTOResponse alteraStatusNotificacao(@RequestParam("status") StatusNotificacao status,
                                               @RequestParam("id") String id,
                                               @RequestHeader("Authorization") String token);

    @PutMapping
    TarefasDTOResponse updateStatus(@RequestBody TarefasDTORequest dto, @RequestParam("id") String id,
                                    @RequestHeader("Authorization") String token);
}