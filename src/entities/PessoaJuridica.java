package entities;

public class PessoaJuridica extends Clientes {
	
	private String cnpj;
	
	public PessoaJuridica() {
		 
	}

	public PessoaJuridica(String nome, String cnpj, String telefone, String email) {
		super(nome, null, telefone, email);
		this.cnpj = cnpj;
	}
	
	public PessoaJuridica(PessoaJuridica pessoaJuridica) {
		super(pessoaJuridica);
		this.cnpj = pessoaJuridica.cnpj;
	}

	public String getCnpj() {
		return cnpj;
	}

	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}

	public void listarDados() {
		System.out.println(getNome() + " \t " + getCnpj() + " \t " + getTelefone() + " \t " + getEmail());
	}

	@Override
	public String toString() {
		return "Clientes [" + getNome() + ", " + cnpj + ", " + getTelefone()
				+ ", " + getEmail() + "]";
	}

}
