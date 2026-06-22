package br.edu.ifms.crud.estudante;

import br.edu.ifms.crud.turma.Turma;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "estudantes", uniqueConstraints = @UniqueConstraint(columnNames = "email"))
public class Estudante {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "Informe o nome do estudante.")
	@Size(max = 100, message = "O nome deve ter no maximo 100 caracteres.")
	@Column(nullable = false, length = 100)
	private String nome;

	@NotBlank(message = "Informe o email do estudante.")
	@Email(message = "Informe um email valido.")
	@Column(nullable = false, unique = true)
	private String email;

	@NotBlank(message = "Informe a senha do estudante.")
	@Size(min = 6, message = "A senha deve ter pelo menos 6 caracteres.")
	@Column(nullable = false)
	private String password;

	@ManyToOne(optional = false)
	@JoinColumn(name = "turma_id", nullable = false)
	private Turma turma;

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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Turma getTurma() {
		return turma;
	}

	public void setTurma(Turma turma) {
		this.turma = turma;
	}
}