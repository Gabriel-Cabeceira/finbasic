package me.dio.finbasic.controllers;

import jakarta.validation.Valid;
import me.dio.finbasic.dtos.SaldoResponse;
import me.dio.finbasic.dtos.TransacaoRequest;
import me.dio.finbasic.facade.FinanceiroFacade;
import me.dio.finbasic.models.Transacao;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TransacaoController {

    private final FinanceiroFacade facade;

    public TransacaoController(FinanceiroFacade facade) {
        this.facade = facade;
    }

    @PostMapping("/transacoes")
    @ResponseStatus(HttpStatus.CREATED)
    public Transacao registrar(@Valid @RequestBody TransacaoRequest request) {
        return facade.registrar(request);
    }

    @GetMapping("/transacoes")
    public List<Transacao> listar() {
        return facade.listar();
    }

    @GetMapping("/saldo")
    public SaldoResponse saldo() {
        return facade.consultarSaldo();
    }
}