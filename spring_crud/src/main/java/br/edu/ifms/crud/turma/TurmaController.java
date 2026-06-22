package br.edu.ifms.crud.turma;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;

@Controller
public class TurmaController {

	private final TurmaService turmaService;

	public TurmaController(TurmaService turmaService) {
		this.turmaService = turmaService;
	}

	@GetMapping("/turmas")
	public String listar(Model model) {
		model.addAttribute("turmas", turmaService.listarTodas());
		return "turmas/lista";
	}

	@GetMapping("/turmas/nova")
	public String nova(Model model) {
		prepararFormulario(model, new Turma(), false);
		return "turmas/formulario";
	}

	@PostMapping("/turmas")
	public String criar(@Valid @ModelAttribute("turma") Turma turma,
			BindingResult bindingResult,
			Model model,
			RedirectAttributes redirectAttributes) {
		if (bindingResult.hasErrors()) {
			prepararFormulario(model, turma, false);
			return "turmas/formulario";
		}

		try {
			turmaService.salvar(turma);
			redirectAttributes.addFlashAttribute("mensagemSucesso", "Turma cadastrada com sucesso.");
			return "redirect:/turmas";
		} catch (IllegalArgumentException exception) {
			bindingResult.rejectValue("nome", "nome.duplicado", exception.getMessage());
			prepararFormulario(model, turma, false);
			return "turmas/formulario";
		}
	}

	@GetMapping("/turmas/{id}/editar")
	public String editar(@PathVariable Long id, Model model) {
		prepararFormulario(model, turmaService.buscarPorId(id), true);
		return "turmas/formulario";
	}

	@PostMapping("/turmas/{id}")
	public String atualizar(@PathVariable Long id,
			@Valid @ModelAttribute("turma") Turma turma,
			BindingResult bindingResult,
			Model model,
			RedirectAttributes redirectAttributes) {
		if (bindingResult.hasErrors()) {
			turma.setId(id);
			prepararFormulario(model, turma, true);
			return "turmas/formulario";
		}

		try {
			turmaService.atualizar(id, turma);
			redirectAttributes.addFlashAttribute("mensagemSucesso", "Turma atualizada com sucesso.");
			return "redirect:/turmas";
		} catch (IllegalArgumentException exception) {
			turma.setId(id);
			bindingResult.rejectValue("nome", "nome.duplicado", exception.getMessage());
			prepararFormulario(model, turma, true);
			return "turmas/formulario";
		}
	}

	@PostMapping("/turmas/{id}/excluir")
	public String excluir(@PathVariable Long id, RedirectAttributes redirectAttributes) {
		try {
			turmaService.remover(id);
			redirectAttributes.addFlashAttribute("mensagemSucesso", "Turma removida com sucesso.");
		} catch (IllegalArgumentException exception) {
			redirectAttributes.addFlashAttribute("mensagemErro", exception.getMessage());
		}
		return "redirect:/turmas";
	}

	private void prepararFormulario(Model model, Turma turma, boolean modoEdicao) {
		model.addAttribute("turma", turma);
		model.addAttribute("modoEdicao", modoEdicao);
		model.addAttribute("paginaTitulo", modoEdicao ? "Editar turma" : "Nova turma");
	}
}