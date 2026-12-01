package br.com.core.barbershop.dto;

import java.time.LocalDateTime;

/**
 * Bloqueio como visitante e cliente podem ver: so o intervalo. O motivo e
 * assunto do dono e fica em BlockedPeriodResponseDto.
 */
public record BlockedPeriodPublicDto(
    LocalDateTime startDateTime,
    LocalDateTime endDateTime
) {
}
