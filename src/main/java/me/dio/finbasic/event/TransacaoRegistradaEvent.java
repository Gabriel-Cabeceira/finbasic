package me.dio.finbasic.event;

import me.dio.finbasic.model.Transacao;

import java.math.BigDecimal;

public record TransacaoRegistradaEvent(Transacao transacao, BigDecimal saldo) {
}
