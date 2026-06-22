package br.edu.ifms.crud.estudante;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;


@ExtendWith(MockitoExtension.class)
class EstudanteServiceTest {

	@Test
	void deveSalvarEstudanteComEmailDisponivel() {
		// Verifica se o service grava um estudante usando e-mail disponivel
            
		// Sugestao:
		// 1: INICIALIZACAO (definir mocks e iniciar entradas da ACAO (Estudante))
		// 2: ACAO: executar a acao (salvar Estudante)
		// 3: VERIFICACAO: realizar asserts com o resultado (pode usar asserts() e mockito.verify() para verificar a chamada correta de metodos)
	}

	@Test
	void naoDeveSalvarEstudanteComEmailDuplicado() {
		// Verifica se o service NAO grava um estudante com e-mail existente
	}

	@Test
	void naoDeveSalvarEstudanteComEmailDuplicadoNormalizado() {
            // Verifica se o service NAO grava um estudante com e-mail normalizado existente
	}

	@Test
	void deveAtualizarEstudanteExistente() {
		// Verifica se eh possivel atualizar nome, email e senha do estudante
	}

	@Test
	void deveLancarErroAoRemoverEstudanteInexistente() {
	}

	@Test
	void naoDeveSalvarEstudanteSemTurmaSelecionada() {
	}
}