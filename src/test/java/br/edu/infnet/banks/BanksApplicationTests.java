package br.edu.infnet.banks;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
@DisplayName("Testes da Aplicação Banks")
class BanksApplicationTests {

    @Test
    @DisplayName("Deve carregar o contexto da aplicação com Testcontainers")
    void deve_carregar_contexto_da_aplicacao() {
    }

}
