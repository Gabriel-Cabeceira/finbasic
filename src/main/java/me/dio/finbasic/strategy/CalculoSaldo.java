package me.dio.finbasic.strategy;

import me.dio.finbasic.model.TipoTransacao;

import java.math.BigDecimal;

public interface CalculoSaldo {
    TipoTransacao getTipo();
    BigDecimal aplicar(BigDecimal saldo, BigDecimal valor);
}
