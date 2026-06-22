package br.edu.ifms.crud.turma;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.edu.ifms.crud.estudante.EstudanteRepository;

@Service
public class TurmaService {

	private final TurmaRepository turmaRepository;
	private final EstudanteRepository estudanteRepository;

	public TurmaService(TurmaRepository turmaRepository, EstudanteRepository estudanteRepository) {
		this.turmaRepository = turmaRepository;
		this.estudanteRepository = estudanteRepository;
	}

	@Transactional(readOnly = true)
	public List<Turma> listarTodas() {
		return turmaRepository.findAll();
	}

	@Transactional(readOnly = true)
	public Turma buscarPorId(Long id) {
		return turmaRepository.findById(id)
			.orElseThrow(() -> new IllegalArgumentException("Turma nao encontrada."));
	}

	@Transactional
	public Turma salvar(Turma turma) {
		String nomeNormalizado = normalizarTexto(turma.getNome());
		if (turmaRepository.existsByNomeIgnoreCase(nomeNormalizado)) {
			throw new IllegalArgumentException("Ja existe uma turma com este nome.");
		}

		turma.setId(null);
		turma.setNome(nomeNormalizado);
		return turmaRepository.save(turma);
	}

	@Transactional
	public Turma atualizar(Long id, Turma dadosAtualizados) {
		Turma turma = buscarPorId(id);
		String nomeNormalizado = normalizarTexto(dadosAtualizados.getNome());
		if (turmaRepository.existsByNomeIgnoreCaseAndIdNot(nomeNormalizado, id)) {
			throw new IllegalArgumentException("Ja existe uma turma com este nome.");
		}

		turma.setNome(nomeNormalizado);
		return turmaRepository.save(turma);
	}

	@Transactional
	public void remover(Long id) {
		if (!turmaRepository.existsById(id)) {
			throw new IllegalArgumentException("Turma nao encontrada.");
		}

		if (estudanteRepository.existsByTurmaId(id)) {
			throw new IllegalArgumentException("Nao e possivel remover a turma porque existem estudantes vinculados.");
		}

		turmaRepository.deleteById(id);
	}

	private String normalizarTexto(String valor) {
		return valor == null ? null : valor.trim();
	}
}