package br.edu.ifms.crud.estudante;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.edu.ifms.crud.turma.Turma;
import br.edu.ifms.crud.turma.TurmaRepository;

@Service
public class EstudanteService {

	private final EstudanteRepository estudanteRepository;
	private final TurmaRepository turmaRepository;

	public EstudanteService(EstudanteRepository estudanteRepository, TurmaRepository turmaRepository) {
		this.estudanteRepository = estudanteRepository;
		this.turmaRepository = turmaRepository;
	}

	@Transactional(readOnly = true)
	public List<Estudante> listarTodos() {
		return estudanteRepository.findAll();
	}

	@Transactional(readOnly = true)
	public Estudante buscarPorId(Long id) {
		return estudanteRepository.findById(id)
			.orElseThrow(() -> new IllegalArgumentException("Estudante nao encontrado."));
	}

	@Transactional
	public Estudante salvar(Estudante estudante) {
		String emailNormalizado = normalizarEmail(estudante.getEmail());
		if (estudanteRepository.existsByEmailIgnoreCase(emailNormalizado)) {
			throw new IllegalArgumentException("Ja existe um estudante com este email.");
		}

		Turma turma = buscarTurmaObrigatoria(estudante);

		estudante.setId(null);
		estudante.setNome(normalizarTexto(estudante.getNome()));
		estudante.setEmail(emailNormalizado);
		estudante.setPassword(estudante.getPassword().trim());
		estudante.setTurma(turma);
		return estudanteRepository.save(estudante);
	}

	@Transactional
	public Estudante atualizar(Long id, Estudante dadosAtualizados) {
		Estudante estudante = buscarPorId(id);
		String emailNormalizado = normalizarEmail(dadosAtualizados.getEmail());
		if (estudanteRepository.existsByEmailIgnoreCaseAndIdNot(emailNormalizado, id)) {
			throw new IllegalArgumentException("Ja existe um estudante com este email.");
		}

		Turma turma = buscarTurmaObrigatoria(dadosAtualizados);

		estudante.setNome(normalizarTexto(dadosAtualizados.getNome()));
		estudante.setEmail(emailNormalizado);
		estudante.setPassword(dadosAtualizados.getPassword().trim());
		estudante.setTurma(turma);
		return estudanteRepository.save(estudante);
	}

	@Transactional
	public void remover(Long id) {
		if (!estudanteRepository.existsById(id)) {
			throw new IllegalArgumentException("Estudante nao encontrado.");
		}
		estudanteRepository.deleteById(id);
	}

	private String normalizarTexto(String valor) {
		return valor == null ? null : valor.trim();
	}

	private String normalizarEmail(String email) {
		return normalizarTexto(email) == null ? null : normalizarTexto(email).toLowerCase();
	}

	private Turma buscarTurmaObrigatoria(Estudante estudante) {
		if (estudante.getTurma() == null || estudante.getTurma().getId() == null) {
			throw new IllegalArgumentException("Informe a turma do estudante.");
		}

		return turmaRepository.findById(estudante.getTurma().getId())
			.orElseThrow(() -> new IllegalArgumentException("Turma nao encontrada."));
	}
}