package entities;

import java.util.ArrayList;
import java.util.List;

public class LojaVirtual {
	
	private List<Clientes> cliente = new ArrayList<>();
	private List<Veiculos> veiculo = new ArrayList<>();
	
	public LojaVirtual() {
		
	}
	
	public LojaVirtual(List<Clientes> cliente, List<Veiculos> veiculo) {
		this.cliente = cliente;
		this.veiculo = veiculo;
	}
	
	public LojaVirtual(LojaVirtual loja) {
		this.cliente = loja.cliente;
		this.veiculo = loja.veiculo;
	}


	public List<Clientes> getCliente() {
		return cliente;
	}

	public void setCliente(List<Clientes> cliente) {
		this.cliente = cliente;
	}

	public List<Veiculos> getVeiculo() {
		return veiculo;
	}

	public void setVeiculo(List<Veiculos> veiculo) {
		this.veiculo = veiculo;
	}
	
	public void realizarVenda(Clientes cliente, Veiculos veiculo) {
		this.cliente.add(cliente);
		this.veiculo.add(veiculo);
	}
	
	public void listarVeiculos() {
		System.out.println("Vaículos cadastrados na loja:");
		System.out.printf("Fabricante \t Modelo \t\t Ano \t Cor \t\t Preço\n");
		for (Veiculos veic : veiculo) {
			String modelo;
			String preco;
			if(veic.getFabricante().length() < 8) {
				modelo = " \t\t " + veic.getModelo();
			} else {
				modelo = " \t " + veic.getModelo();
			}
			
			if(veic.getModelo().length() < 8) {
				modelo += "\t\t ";
			} else {
				modelo += " \t ";
			}
			
			if(veic.getCor().length() <= 6) {
				preco = " \t\t ";
			} else {
				preco = " \t ";
			}	
			System.out.println(veic.getFabricante() + modelo + veic.getAnoDeFabricacao() + 
					" \t " + veic.getCor() + preco + veic.getPreco());
		}		
	}

	@Override
	public String toString() {
		return "LojaVirtual [cliente=" + cliente + ", veiculo=" + veiculo + "]";
	}	

}
