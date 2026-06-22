package br.edu.ifms.crud.turma;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.edu.ifms.crud.estudante.EstudanteRepository;

@ExtendWith(MockitoExtension.class)
class TurmaServiceTest {

	@Test
	void deveSalvarTurmaComNomeDisponivel() {
		// Verifica se o service grava um estudante usando e-mail disponivel
            
		// Sugestao:
		// 1: INICIALIZACAO (definir mocks e iniciar entradas da ACAO (Estudante))
		// 2: ACAO: executar a acao (salvar Estudante)
		// 3: VERIFICACAO: realizar asserts com o resultado (pode usar asserts() e mockito.verify() para verificar a chamada correta de metodos)
	}

	@Test
	void naoDeveSalvarTurmaComNomeDuplicado() {
		
	}

	@Test
	void deveAtualizarTurmaExistente() {
		
	}

	@Test
	void naoDeveRemoverTurmaComEstudantesVinculados() {
		
	}
}