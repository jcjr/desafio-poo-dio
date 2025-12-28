package entities;

public class PessoaFisica extends Clientes {
	
	private String cpf;
	
	public PessoaFisica() {
		 
	}

	public PessoaFisica(String nome, String cpf, String telefone, String email) {
		super(nome, null, telefone, email);
		this.cpf = cpf;
	}
	
	public PessoaFisica(PessoaFisica pessoaFisica) {
		super(pessoaFisica);
		this.cpf = pessoaFisica.cpf;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public void listarDados() {
		System.out.println(getNome() + " \t " + getCpf() + " \t\t " + getTelefone() + " \t " + getEmail());
	}

	@Override
	public String toString() {
		return "Clientes [" + getNome() + ", " + cpf + ", " + getTelefone()
				+ ", " + getEmail() + "]";
	}

}
