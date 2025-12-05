package br.edu.infnet.banks.controller;

import br.edu.infnet.banks.model.Bank;
import br.edu.infnet.banks.service.BankService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/banks")
@RequiredArgsConstructor
public class BankController {

    private final BankService bankService;

    @GetMapping
    public Flux<Bank> getAllBanks() {
        return bankService.getAllBanks();
    }

    @GetMapping("/{id}")
    public Mono<Bank> getBankById(@PathVariable Long id) {
        return bankService.getBankById(id);
    }

    @GetMapping("/code/{code}")
    public Mono<Bank> getBankByCode(@PathVariable Integer code) {
        return bankService.getBankByCode(code);
    }

    @PostMapping("/sync")
    @ResponseStatus(HttpStatus.CREATED)
    public Flux<Bank> syncBanksFromApi() {
        return bankService.fetchAndSaveBanksFromApi();
    }
}
