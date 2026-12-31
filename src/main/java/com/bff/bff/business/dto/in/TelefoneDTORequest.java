package com.bff.bff.business.dto.in;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
public class TelefoneDTORequest {
    private String numero;
    private String ddd;
}
