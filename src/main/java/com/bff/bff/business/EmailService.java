package com.bff.bff.business;


import com.bff.bff.business.dto.in.TarefasDTORequest;
import com.bff.bff.business.dto.out.TarefasDTOResponse;
import com.bff.bff.infrastructure.client.EmailClient;
import com.bff.bff.infrastructure.client.TarefasClient;
import com.bff.bff.infrastructure.client.enums.StatusNotificacao;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmailService {
    private final EmailClient emailClient;

    public void enviarEmal(TarefasDTOResponse  dto) {
        emailClient.enviarEmail(dto);
    }

    }
