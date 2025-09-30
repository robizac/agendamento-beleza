package br.com.postech.agendamentobeleza;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Classe de teste principal para verificar o carregamento do contexto da aplicação Spring Boot.
 * <p>
 * Usa a anotação {@code @SpringBootTest} para iniciar o contexto da aplicação
 * (incluindo todas as configurações, beans e dependências) de forma integrada,
 * simulando o ambiente de execução real.
 */
@SpringBootTest
class AgendamentoBelezaApplicationTests {

	/**
	 * Teste básico para garantir que o contexto da aplicação é carregado com sucesso.
	 * <p>
	 * Se o método for executado sem lançar exceções, significa que todos os
	 * componentes (services, repositories, controllers, etc.) foram
	 * inicializados corretamente pelo Spring.
	 */
	@Test
	void contextLoads() {
		// Este é um teste de fumaça (smoke test) que apenas verifica o carregamento
		// do contexto. Testes de unidade e integração mais detalhados
		// devem ser implementados em classes separadas.
	}

}
