package br.com.postech.agendamentobeleza;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principal de inicialização da aplicação de Agendamento de Beleza.
 * <p>
 * A anotação {@code @SpringBootApplication} é um atalho que combina:
 * <ul>
 * <li>{@code @Configuration}: Marca a classe como uma fonte de definição de beans para o contexto de aplicação.</li>
 * <li>{@code @EnableAutoConfiguration}: Habilita a configuração automática do Spring Boot.</li>
 * <li>{@code @ComponentScan}: Habilita a varredura de componentes (Component Scanning)
 * para encontrar e registrar todos os componentes, serviços, controladores e repositórios.</li>
 * </ul>
 */
@SpringBootApplication
public class AgendamentoBelezaApplication {

	/**
	 * O método principal que utiliza o {@code SpringApplication.run()} para
	 * iniciar a aplicação Spring Boot.
	 *
	 * @param args Argumentos da linha de comando.
	 */
	public static void main(String[] args) {
		SpringApplication.run(AgendamentoBelezaApplication.class, args);
	}

}
