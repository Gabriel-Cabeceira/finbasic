package me.dio.finbasic.events;

import me.dio.finbasic.models.Transacao;

import java.math.BigDecimal;

public record TransacaoRegistradaEvent(Transacao transacao, BigDecimal saldo) {
}
