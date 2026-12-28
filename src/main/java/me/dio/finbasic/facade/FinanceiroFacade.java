package me.dio.finbasic.facade;

import me.dio.finbasic.dtos.SaldoResponse;
import me.dio.finbasic.dtos.TransacaoRequest;
import me.dio.finbasic.events.TransacaoRegistradaEvent;
import me.dio.finbasic.models.Transacao;
import me.dio.finbasic.services.TransacaoService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FinanceiroFacade {

    private final TransacaoService service;
    private final ApplicationEventPublisher publisher;

    public FinanceiroFacade(TransacaoService service, ApplicationEventPublisher publisher) {
        this.service = service;
        this.publisher = publisher;
    }

    public Transacao registrar(TransacaoRequest request) {
        Transacao salva = service.salvar(new Transacao(
                request.descricao(), request.valor(), request.tipo(), request.data()));

        publisher.publishEvent(new TransacaoRegistradaEvent(salva, service.calcularSaldo()));
        return salva;
    }

    public List<Transacao> listar() {
        return service.listar();
    }

    public SaldoResponse consultarSaldo() {
        return new SaldoResponse(service.calcularSaldo());
    }
}