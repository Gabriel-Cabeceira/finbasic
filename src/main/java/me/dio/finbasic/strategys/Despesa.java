package me.dio.finbasic.strategys;

import me.dio.finbasic.models.TipoTransacao;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component // Aqui eu aplico o singleton
public class Despesa implements CalculoSaldo {

    @Override
    public TipoTransacao getTipo() {
        return TipoTransacao.DESPESA;
    }

    @Override
    public BigDecimal aplicar(BigDecimal saldo, BigDecimal valor) {
        return saldo.subtract(valor);
    }
}
