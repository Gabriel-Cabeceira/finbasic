package me.dio.finbasic.strategys;

import me.dio.finbasic.models.TipoTransacao;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component // Aqui eu aplico o singleton
public class Receita implements CalculoSaldo{

    @Override
    public TipoTransacao getTipo() {
        return TipoTransacao.RECEITA;
    }

    @Override
    public BigDecimal aplicar(BigDecimal saldo, BigDecimal valor) {
        return saldo.add(valor);
    }
}
