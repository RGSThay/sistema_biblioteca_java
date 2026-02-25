package application;

import java.util.Locale;
import java.util.Scanner;
import entities.Livro;
import java.util.ArrayList;
import java.util.List;

public class Cadastro {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		List<Livro> lista = new ArrayList<>();
		
		System.out.print("Deseja adicionar um Livro? S/N");
		String resp = sc.next();
		sc.nextLine();
		System.out.println("");

		
		while(resp.equalsIgnoreCase("S")) {
			System.out.print("Nome do Livro: ");
			String nome = sc.nextLine();
			System.out.print("Autor: ");
			String autor = sc.nextLine();
			System.out.print("Sessão: ");
			String sessao = sc.nextLine();
			System.out.print("Id: ");
			Integer id = sc.nextInt();
			sc.nextLine();
			System.out.print("Preço: ");
			Float preco = sc.nextFloat();
			sc.nextLine();
			
			Livro novoLivro = new Livro(nome, autor, sessao, id, preco);
			lista.add(novoLivro);
			
			System.out.println("");
			System.out.println("Livro adicionado com sucesso!");
			System.out.println("");

			
			System.out.print("Deseja adicionar mais algum livro? S/N?:");
			resp = sc.nextLine();
			
			while(!resp.equalsIgnoreCase("S") && !resp.equalsIgnoreCase("N")) {
				System.out.println("");
				System.out.println("ERRO! Digite S para Sim ou N para Não!");
				System.out.print("Deseja adicionar mais algum livro? S/N?:");
				resp = sc.nextLine();
			}
			
			if(resp.equalsIgnoreCase("N")) {
				System.out.println("");
				System.out.println("Fim!");
				break;
			}
			
		}
		
		System.out.println("Deseja ver a lista de livros? S/N: ");
		resp = sc.nextLine();
		while(!resp.equalsIgnoreCase("S") && !resp.equalsIgnoreCase("N")) {
			System.out.println("ERRO!");
			System.out.print("Deseja ver a lista de livros? S/N: ");
			resp = sc.nextLine();
		}
		if(resp.equalsIgnoreCase("S")) {
			for(Livro livro: lista) {
				System.out.print(livro);
			}
		}
		
		
		sc.close();
	}

}
