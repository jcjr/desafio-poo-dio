package entities;

public class Clientes {
	
	private String nome;
	private String cpf;
	private String telefone;
	private String email;
	
	public Clientes() {
		 
	}

	public Clientes(String nome, String cpf, String telefone, String email) {
		super();
		this.nome = nome;
		this.cpf = cpf;
		this.telefone = telefone;
		this.email = email;
	}
	
	public Clientes(Clientes cliente) {
		this.nome = cliente.nome;
		this.cpf = cliente.cpf;
		this.telefone = cliente.telefone;
		this.email = cliente.email;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}


	@Override
	public String toString() {
		return "Clientes [" + nome + ", " + cpf + ", " + telefone
				+ ", " + email + "]";
	}

}
