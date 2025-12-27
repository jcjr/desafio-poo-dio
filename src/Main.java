import java.util.ArrayList;
import java.util.List;

import entities.Clientes;
import entities.LojaVirtual;
import entities.Veiculos;

public class Main {

	public static void main(String[] args) {
		
		Clientes cliente1 = new Clientes("José Maria", "123.456.789-00", "(21) 99855-5472", "jose@maria.com");
		Clientes cliente2 = new Clientes("Maria Joaquina", "987.654.321-00", "(21) 99876-5432", "mariaj@gmail.com");
		Clientes cliente3 = new Clientes("Alisson Becker", "456.789.123-00", "(31) 93456-7890", "alisson@gmail.com");
		
		Veiculos veiculo1 = new Veiculos("Ford", "Fiesta", 2015, "Prata", 35000.00);
		Veiculos veiculo2 = new Veiculos("Chevrolet", "Onix", 2018, "Preto", 45000.00);
		Veiculos veiculo3 = new Veiculos("Volkswagen", "Gol", 2012, "Branco", 25000.00);
		Veiculos veiculo4 = new Veiculos("Hyundai", "HB20", 2020, "Vermelho", 60000.00);
		Veiculos veiculo5 = new Veiculos("Toyota", "Corolla", 2019, "Azul", 80000.00);
		Veiculos veiculo6 = new Veiculos("Honda", "Civic", 2017, "Cinza", 70000.00);
		
		List<Clientes> clientesCadastrados = new ArrayList<>();
		clientesCadastrados.add(cliente1);
		clientesCadastrados.add(cliente2);
		clientesCadastrados.add(cliente3);
		
		List<Veiculos> veiculosDisponiveis = new ArrayList<>();
		veiculosDisponiveis.add(veiculo1);
		veiculosDisponiveis.add(veiculo2);
		veiculosDisponiveis.add(veiculo3);
		veiculosDisponiveis.add(veiculo4);
		veiculosDisponiveis.add(veiculo5);
			
		LojaVirtual loja = new LojaVirtual();
		loja.realizarVenda(cliente1, veiculo2);
		loja.realizarVenda(cliente2, veiculo4);
		loja.realizarVenda(cliente1, veiculo1);
		loja.realizarVenda(cliente3, veiculo5);
		
		System.out.println("Clientes cadastrados na loja:");
		System.out.printf("Nome \t\t CPF \t\t Telefone: \t\t Email\n");
		for (Clientes cliente : clientesCadastrados) {
			System.out.println(cliente.getNome() + " \t " + cliente.getCpf() + " \t " + cliente.getTelefone() + " \t " + cliente.getEmail());
		}
		
		System.out.println();
		
		System.out.println(loja.listarVeiculos());
		
		/*System.out.println("Vaículos cadastrados na loja:");
		System.out.printf("Fabricante \t Modelo \t\t Ano \t Cor \t\t Preço\n");
		for (Veiculos veiculo : veiculosDisponiveis) {
			String modelo;
			String preco;
			if(veiculo.getFabricante().length() < 8) {
				modelo = " \t\t " + veiculo.getModelo();
			} else {
				modelo = " \t " + veiculo.getModelo();
			}
			
			if(veiculo.getModelo().length() < 8) {
				modelo += "\t\t ";
			} else {
				modelo += " \t ";
			}
			
			if(veiculo.getCor().length() <= 6) {
				preco = " \t\t ";
			} else {
				preco = " \t ";
			}
			
			System.out.println(veiculo.getFabricante() + modelo + veiculo.getAnoDeFabricacao() + " \t " + veiculo.getCor() + preco + veiculo.getPreco());	
		}	*/
	}

}
