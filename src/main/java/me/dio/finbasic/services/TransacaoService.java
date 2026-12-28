package me.dio.finbasic.services;

import me.dio.finbasic.models.TipoTransacao;
import me.dio.finbasic.models.Transacao;
import me.dio.finbasic.repository.TransacaoRepository;
import me.dio.finbasic.strategys.CalculoSaldo;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class TransacaoService {

    private final TransacaoRepository repository;
    private final Map<TipoTransacao, CalculoSaldo> estrategias;

    public TransacaoService(
            TransacaoRepository repository,
            List<CalculoSaldo> estrategias
    ) {
        this.repository = repository;
        this.estrategias = estrategias.stream()
                .collect(Collectors.toMap(CalculoSaldo::getTipo, Function.identity()));
    }

    public Transacao salvar(Transacao transacao) {
        return repository.save(transacao);
    }

    public List<Transacao> listar() {
        return repository.findAll();
    }

    public BigDecimal calcularSaldo() {
        BigDecimal saldo = BigDecimal.ZERO;
        for (Transacao transacao : repository.findAll()) {
            saldo = estrategias.get(transacao.getTipo()).aplicar(saldo, transacao.getValor());
        }
        return saldo;
    }
}
