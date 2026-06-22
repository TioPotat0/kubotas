package br.edu.ifms.crud.estudante;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.edu.ifms.crud.turma.Turma;
import br.edu.ifms.crud.turma.TurmaService;
import jakarta.validation.Valid;

@Controller
public class EstudanteController {

	private final EstudanteService estudanteService;
	private final TurmaService turmaService;

	public EstudanteController(EstudanteService estudanteService, TurmaService turmaService) {
		this.estudanteService = estudanteService;
		this.turmaService = turmaService;
	}

	@GetMapping("/")
	public String redirecionarParaLista() {
		return "redirect:/estudantes";
	}

	@GetMapping("/estudantes")
	public String listar(Model model) {
		model.addAttribute("estudantes", estudanteService.listarTodos());
		return "estudantes/lista";
	}

	@GetMapping("/estudantes/novo")
	public String novo(Model model) {
		Estudante estudante = new Estudante();
		estudante.setTurma(new Turma());
		prepararFormulario(model, estudante, false);
		return "estudantes/formulario";
	}

	@PostMapping("/estudantes")
	public String criar(@Valid @ModelAttribute("estudante") Estudante estudante,
			BindingResult bindingResult,
			Model model,
			RedirectAttributes redirectAttributes) {
		validarTurmaSelecionada(estudante, bindingResult);
		if (bindingResult.hasErrors()) {
			prepararFormulario(model, estudante, false);
			return "estudantes/formulario";
		}

		try {
			estudanteService.salvar(estudante);
			redirectAttributes.addFlashAttribute("mensagemSucesso", "Estudante cadastrado com sucesso.");
			return "redirect:/estudantes";
		} catch (IllegalArgumentException exception) {
			adicionarErroDeNegocio(bindingResult, exception.getMessage());
			prepararFormulario(model, estudante, false);
			return "estudantes/formulario";
		}
	}

	@GetMapping("/estudantes/{id}/editar")
	public String editar(@PathVariable Long id, Model model) {
		prepararFormulario(model, estudanteService.buscarPorId(id), true);
		return "estudantes/formulario";
	}

	@PostMapping("/estudantes/{id}")
	public String atualizar(@PathVariable Long id,
			@Valid @ModelAttribute("estudante") Estudante estudante,
			BindingResult bindingResult,
			Model model,
			RedirectAttributes redirectAttributes) {
		validarTurmaSelecionada(estudante, bindingResult);
		if (bindingResult.hasErrors()) {
			estudante.setId(id);
			prepararFormulario(model, estudante, true);
			return "estudantes/formulario";
		}

		try {
			estudanteService.atualizar(id, estudante);
			redirectAttributes.addFlashAttribute("mensagemSucesso", "Estudante atualizado com sucesso.");
			return "redirect:/estudantes";
		} catch (IllegalArgumentException exception) {
			estudante.setId(id);
			adicionarErroDeNegocio(bindingResult, exception.getMessage());
			prepararFormulario(model, estudante, true);
			return "estudantes/formulario";
		}
	}

	@PostMapping("/estudantes/{id}/excluir")
	public String excluir(@PathVariable Long id, RedirectAttributes redirectAttributes) {
		estudanteService.remover(id);
		redirectAttributes.addFlashAttribute("mensagemSucesso", "Estudante removido com sucesso.");
		return "redirect:/estudantes";
	}

	private void prepararFormulario(Model model, Estudante estudante, boolean modoEdicao) {
		if (estudante.getTurma() == null) {
			estudante.setTurma(new Turma());
		}
		model.addAttribute("estudante", estudante);
		model.addAttribute("turmas", turmaService.listarTodas());
		model.addAttribute("modoEdicao", modoEdicao);
		model.addAttribute("paginaTitulo", modoEdicao ? "Editar estudante" : "Novo estudante");
	}

	private void validarTurmaSelecionada(Estudante estudante, BindingResult bindingResult) {
		if (estudante.getTurma() == null || estudante.getTurma().getId() == null) {
			bindingResult.rejectValue("turma", "turma.obrigatoria", "Informe a turma do estudante.");
		}
	}

	private void adicionarErroDeNegocio(BindingResult bindingResult, String mensagem) {
		if ("Ja existe um estudante com este email.".equals(mensagem)) {
			bindingResult.rejectValue("email", "email.duplicado", mensagem);
			return;
		}

		if ("Informe a turma do estudante.".equals(mensagem) || "Turma nao encontrada.".equals(mensagem)) {
			bindingResult.rejectValue("turma", "turma.invalida", mensagem);
		}
	}
}