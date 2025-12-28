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
		
	public void listarVeiculos() {
		System.out.println("Vaículos cadastrados na loja:");
		System.out.printf("FABRICANTE \t MODELO \t\t ANO \t COR \t\t PREÇO\n");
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
					" \t " + veic.getCor() + preco + String.format("R$ %.2f", veic.getPreco()));
		}		
	}
	
	public void realizarVenda(Clientes cliente, Veiculos veiculo) {
		this.cliente.add(cliente);
		this.veiculo.add(veiculo);
	}
	
	public void listarVendas() {
		System.out.println("Vendas realizadas:");
		System.out.printf("CLIENTE \t\t VEÍCULO \t PREÇO\n");
		for (int i = 0; i < cliente.size(); i++) {
			String nomeCliente;
			String modeloVeiculo;
			if(cliente.get(i).getNome().length() < 8) {
				nomeCliente = cliente.get(i).getNome() + " \t\t ";
			} else {
				nomeCliente = cliente.get(i).getNome() + " \t ";
			}
			
			if(veiculo.get(i).getModelo().length() <= 6) {
				modeloVeiculo = veiculo.get(i).getModelo() + " \t\t ";
			} else {
				modeloVeiculo = veiculo.get(i).getModelo() + " \t ";
			}
			
			System.out.println(nomeCliente + modeloVeiculo +
					String.format("R$ %.2f", veiculo.get(i).getPreco()));
		}		
		
		double somaTotal = getCliente().stream()
				.mapToDouble(c -> {
					int index = getCliente().indexOf(c);
					return getVeiculo().get(index).getPreco();
				})
				.sum();
		System.out.printf("\nValor total das vendas: R$ %.2f\n", somaTotal);
	}

	@Override
	public String toString() {
		return "LojaVirtual [cliente=" + cliente + ", veiculo=" + veiculo + "]";
	}	

}
