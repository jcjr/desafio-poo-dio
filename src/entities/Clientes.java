package entities;

public abstract class Clientes {
	
	private String nome;
	private String endereco;
	private String telefone;
	private String email;
	
	public Clientes() {
		 
	}

	public Clientes(String nome, String endereco, String telefone, String email) {
		this.nome = nome;
		this.endereco = endereco;
		this.telefone = telefone;
		this.email = email;
	}
	
	public Clientes(Clientes cliente) {
		this.nome = cliente.nome;
		this.endereco = cliente.endereco;
		this.telefone = cliente.telefone;
		this.email = cliente.email;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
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
		return "Clientes [" + nome + ", " + endereco + ", " + telefone
				+ ", " + email + "]";
	}

}
