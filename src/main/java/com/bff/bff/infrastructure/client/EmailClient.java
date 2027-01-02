package com.bff.bff.infrastructure.client;


import com.bff.bff.business.dto.in.TarefasDTORequest;
import com.bff.bff.business.dto.out.TarefasDTOResponse;
import com.bff.bff.infrastructure.client.enums.StatusNotificacao;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@FeignClient(name = "notificacao", url = "${notificacao.url}")
public interface EmailClient {

    void enviarEmail(@RequestBody TarefasDTOResponse dto);
}