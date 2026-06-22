package br.edu.ifms.crud.turma;

import java.util.ArrayList;
import java.util.List;

import br.edu.ifms.crud.estudante.Estudante;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "turmas", uniqueConstraints = @UniqueConstraint(columnNames = "nome"))
public class Turma {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "Informe o nome da turma.")
	@Size(max = 100, message = "O nome deve ter no maximo 100 caracteres.")
	@Column(nullable = false, length = 100, unique = true)
	private String nome;

	@OneToMany(mappedBy = "turma")
	private List<Estudante> estudantes = new ArrayList<>();

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public List<Estudante> getEstudantes() {
		return estudantes;
	}

	public void setEstudantes(List<Estudante> estudantes) {
		this.estudantes = estudantes;
	}
}