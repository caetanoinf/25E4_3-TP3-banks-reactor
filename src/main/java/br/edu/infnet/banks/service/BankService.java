package br.edu.infnet.banks.service;

import br.edu.infnet.banks.dto.BankApiResponse;
import br.edu.infnet.banks.model.Bank;
import br.edu.infnet.banks.repository.BankRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
@Slf4j
public class BankService {

    private final WebClient webClient;
    private final BankRepository bankRepository;

    public Flux<Bank> fetchAndSaveBanksFromApi() {
        log.info("Fetching banks from BrasilAPI");

        return webClient.get()
                .retrieve()
                .bodyToFlux(BankApiResponse.class)
                .flatMap(this::convertAndSave)
                .doOnComplete(() -> log.info("Finished fetching and saving banks"))
                .doOnError(error -> log.error("Error fetching banks from API", error));
    }

    private Mono<Bank> convertAndSave(BankApiResponse response) {
        Bank bank = new Bank();
        bank.setIspb(response.getIspb());
        bank.setName(response.getName());
        bank.setCode(response.getCode());
        bank.setFullName(response.getFullName());

        return bankRepository.save(bank);
    }

    public Flux<Bank> getAllBanks() {
        return bankRepository.findAll();
    }

    public Mono<Bank> getBankById(Long id) {
        return bankRepository.findById(id);
    }

    public Mono<Bank> getBankByCode(Integer code) {
        return bankRepository.findByCode(code);
    }

    public Mono<Bank> getBankByIspb(String ispb) {
        return bankRepository.findByIspb(ispb);
    }

    public Mono<Bank> saveBank(Bank bank) {
        return bankRepository.save(bank);
    }

    public Mono<Void> deleteBank(Long id) {
        return bankRepository.deleteById(id);
    }

    public Mono<Long> countBanks() {
        return bankRepository.count();
    }
}
