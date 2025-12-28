import java.util.ArrayList;
import java.util.List;

import entities.Clientes;
import entities.LojaVirtual;
import entities.PessoaFisica;
import entities.PessoaJuridica;
import entities.Veiculos;

public class Main {

	public static void main(String[] args) {
		
		List<Clientes> clientesCadastrados = new ArrayList<>();
		clientesCadastrados.add(new PessoaFisica("José Maria", "123.456.789-00", "(84) 99855-5472", "josemaria@gmail.com"));
		clientesCadastrados.add(new PessoaFisica("Maria Joaquina", "987.654.321-00", "(85) 99876-5432", "mariaj@gmail.com"));
		clientesCadastrados.add(new PessoaFisica("Alisson Becker", "456.789.123-00", "(31) 93456-7890", "alisson@gmail.com"));
		
		clientesCadastrados.add(new PessoaJuridica("Empresa X", "12.345.678/0001-00", "(83) 91234-5678", "empresax@gmail.com"));
		clientesCadastrados.add(new PessoaJuridica("Empresa Y", "98.765.432/0001-00", "(88) 98765-4321", "empresay@gmail.com"));
		clientesCadastrados.add(new PessoaJuridica("Empresa Z", "45.678.912/0001-00", "(21) 93456-1234", "empresaz@gmail.com"));
		
		List<Veiculos> veiculosDisponiveis = new ArrayList<>();
		veiculosDisponiveis.add(new Veiculos("Ford", "Fiesta", 2015, "Prata", 35000.00));
		veiculosDisponiveis.add(new Veiculos("Chevrolet", "Onix", 2018, "Preto", 45000.00));
		veiculosDisponiveis.add(new Veiculos("Volkswagen", "Gol", 2012, "Branco", 25000.00));
		veiculosDisponiveis.add(new Veiculos("Hyundai", "HB20", 2020, "Vermelho", 60000.00));
		veiculosDisponiveis.add(new Veiculos("Toyota", "Corolla", 2019, "Azul", 80000.00));
		veiculosDisponiveis.add(new Veiculos("Honda", "Civic", 2017, "Cinza", 70000.00));
		veiculosDisponiveis.add(new Veiculos("Nissan", "Versa", 2016, "Prata", 40000.00));
		veiculosDisponiveis.add(new Veiculos("Renault", "Sandero", 2014, "Preto", 30000.00));
			
		LojaVirtual loja = new LojaVirtual();
		loja.realizarVenda(clientesCadastrados.get(0), veiculosDisponiveis.get(1));
		loja.realizarVenda(clientesCadastrados.get(1), veiculosDisponiveis.get(3));
		loja.realizarVenda(clientesCadastrados.get(0), veiculosDisponiveis.get(0));
		loja.realizarVenda(clientesCadastrados.get(2), veiculosDisponiveis.get(4));
		loja.realizarVenda(clientesCadastrados.get(3), veiculosDisponiveis.get(2));
		loja.realizarVenda(clientesCadastrados.get(4), veiculosDisponiveis.get(5));
		loja.realizarVenda(clientesCadastrados.get(5), veiculosDisponiveis.get(7));
		loja.realizarVenda(clientesCadastrados.get(4), veiculosDisponiveis.get(6));
		
		System.out.println("Clientes cadastrados na loja:");
		System.out.printf("NOME \t\t CPF/CNPJ \t\t TELEFONE \t\t EMAIL\n");
		for(Clientes cd: clientesCadastrados) {
			if(cd instanceof PessoaFisica) {
				PessoaFisica pf = (PessoaFisica) cd;
				pf.listarDados();
				continue;
			} else {
				PessoaJuridica pj = (PessoaJuridica) cd;
				pj.listarDados();
				continue;
			}
		}
		
		System.out.printf("\n--------------------------------------------------------\n\n");
		
		loja.listarVeiculos();
		
		System.out.printf("\n--------------------------------------------------------\n\n");
		
		loja.listarVendas();
		
	}

}
