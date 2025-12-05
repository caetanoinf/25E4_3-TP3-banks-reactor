package br.edu.infnet.banks.repository;

import br.edu.infnet.banks.model.Bank;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface BankRepository extends ReactiveCrudRepository<Bank, Long> {
    Mono<Bank> findByCode(Integer code);
    Mono<Bank> findByIspb(String ispb);
}
