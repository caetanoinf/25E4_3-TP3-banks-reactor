package br.edu.infnet.banks.controller;

import br.edu.infnet.banks.TestcontainersConfiguration;
import br.edu.infnet.banks.config.TestWebClientConfig;
import br.edu.infnet.banks.model.Bank;
import br.edu.infnet.banks.repository.BankRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Import({TestcontainersConfiguration.class, TestWebClientConfig.class})
@DisplayName("Testes de Integração do Controller de Bancos")
class BankControllerTest {

    @Autowired
    WebTestClient webTestClient;

    @Autowired
    BankRepository bankRepository;

    @BeforeEach
    void setUp() {
        bankRepository.deleteAll().block();
    }

    @Test
    @DisplayName("Deve retornar todos os bancos do banco de dados")
    void deve_retornar_todos_os_bancos() {
        Bank bank1 = new Bank(null, "11111111", "Banco 1", 101, "Banco Um");
        Bank bank2 = new Bank(null, "22222222", "Banco 2", 202, "Banco Dois");
        bankRepository.save(bank1).block();
        bankRepository.save(bank2).block();

        webTestClient.get()
                .uri("/api/banks")
                .accept(MediaType.APPLICATION_JSON)
                .exchange()
                .expectStatus().isOk()
                .expectHeader().contentType(MediaType.APPLICATION_JSON)
                .expectBodyList(Bank.class)
                .hasSize(2);
    }

    @Test
    @DisplayName("Deve retornar banco por ID")
    void deve_retornar_banco_por_id() {
        Bank bank = new Bank(null, "33333333", "Banco Teste", 303, "Banco Teste S.A.");
        Bank savedBank = bankRepository.save(bank).block();

        webTestClient.get()
                .uri("/api/banks/{id}", savedBank.getId())
                .accept(MediaType.APPLICATION_JSON)
                .exchange()
                .expectStatus().isOk()
                .expectHeader().contentType(MediaType.APPLICATION_JSON)
                .expectBody(Bank.class)
                .value(b -> {
                    assert b.getId().equals(savedBank.getId());
                    assert b.getIspb().equals("33333333");
                    assert b.getName().equals("Banco Teste");
                });
    }

    @Test
    @DisplayName("Deve retornar banco por código")
    void deve_retornar_banco_por_codigo() {
        Bank bank = new Bank(null, "44444444", "Banco Code", 404, "Banco Code Ltda.");
        bankRepository.save(bank).block();

        webTestClient.get()
                .uri("/api/banks/code/{code}", 404)
                .accept(MediaType.APPLICATION_JSON)
                .exchange()
                .expectStatus().isOk()
                .expectHeader().contentType(MediaType.APPLICATION_JSON)
                .expectBody(Bank.class)
                .value(b -> {
                    assert b.getCode().equals(404);
                    assert b.getName().equals("Banco Code");
                });
    }
}
