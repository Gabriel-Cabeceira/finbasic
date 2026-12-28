package me.dio.finbasic.events;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;


@Component
public class AlertaSaldoListener {

    private static final Logger log = LoggerFactory.getLogger(AlertaSaldoListener.class);

    @EventListener
    public void verificarSaldo(TransacaoRegistradaEvent event) {
        if (event.saldo().signum() < 0) {
            log.warn("Saldo negativo {} após a transação '{}'", event.saldo(), event.transacao().getDescricao());
        }
    }
}
