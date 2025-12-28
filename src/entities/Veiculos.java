package entities;

public class Veiculos {
	
	private String fabricante;
	private String modelo;
	private int anoDeFabricacao;
	private String cor;
	private double preco;
	
	public Veiculos() {
		
	}
	
	public Veiculos(String fabricante, String modelo, int anoDeFabricacao, String cor, double preco) {
		this.fabricante = fabricante;
		this.modelo = modelo;
		this.anoDeFabricacao = anoDeFabricacao;
		this.cor = cor;
		this.preco = preco;
	}
	
	public Veiculos(Veiculos veiculo) {
		this.fabricante = veiculo.fabricante;
		this.modelo = veiculo.modelo;
		this.anoDeFabricacao = veiculo.anoDeFabricacao;
		this.cor = veiculo.cor;
		this.preco = veiculo.preco;
	}

	public String getFabricante() {
		return fabricante;
	}

	public void setFabricante(String fabricante) {
		this.fabricante = fabricante;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public int getAnoDeFabricacao() {
		return anoDeFabricacao;
	}

	public void setAnoDeFabricacao(int anoDeFabricacao) {
		this.anoDeFabricacao = anoDeFabricacao;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}

	@Override
	public String toString() {
		return "Veiculos [" + fabricante + ", " + modelo + ", " + anoDeFabricacao + 
			   ", " + cor + ", R$ " + preco + "]";
	}
	
}
