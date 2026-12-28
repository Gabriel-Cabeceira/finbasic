package me.dio.finbasic.dtos;

import jakarta.validation.constraints.*;
import me.dio.finbasic.models.TipoTransacao;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TransacaoRequest(
        @NotBlank(message = "A descrição é obrigatória")
        @Size(max = 255, message = "A descrição deve ter no máximo 255 caracteres")
        String descricao,

        @NotNull(message = "O valor é obrigatório")
        @Positive(message = "O valor deve ser maior que zero")
        @Digits(integer = 15, fraction = 2, message = "Use até 15 dígitos inteiros e 2 decimais")
        BigDecimal valor,

        @NotNull(message = "O tipo é obrigatório")
        TipoTransacao tipo,

        @NotNull(message = "A data é obrigatória")
        LocalDate data
) {
}