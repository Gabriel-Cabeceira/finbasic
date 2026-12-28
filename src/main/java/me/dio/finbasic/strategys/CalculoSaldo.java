package me.dio.finbasic.strategys;

import me.dio.finbasic.models.TipoTransacao;

import java.math.BigDecimal;

public interface CalculoSaldo {
    TipoTransacao getTipo();
    BigDecimal aplicar(BigDecimal saldo, BigDecimal valor);
}
