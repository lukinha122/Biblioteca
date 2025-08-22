package applicatio;

import java.util.Locale;
import java.util.Scanner;

import dados.Locatario;
import entities.Livro;
import util.Emprestimo;

public class Programa {

	public static void main(String[] args) {
		
			Locale.setDefault(Locale.US);
			Scanner sc = new Scanner(System.in);
			
			Emprestimo emprestimo; Livro livro; Locatario locatario;
			
			System.out.print("Entre com o nome da conta: ");
			String nome = sc.next();
			sc.next();
			System.out.print("Entre com o ID da conta: ");
			int id = sc.nextInt();
			locatario = new Locatario(nome, id);
			
			System.out.print("Deseja alugar algum livro:  ? (y/n) ");
			char resp = sc.next().charAt(0);
			       if(resp == 'y'){
			    	   System.out.println("Qual livro deseja alugar ?   :");
			    	   sc.nextLine();
			    	   String nomeLivro = sc.nextLine();
			    	   
			    	   System.out.print("Informe o nome do Autor   :");
			    	   sc.nextLine();
			    	   String autorLivro = sc.nextLine();
			    	   
			    	   livro = new Livro(nomeLivro, autorLivro);
			    	   emprestimo = new Emprestimo( locatario, livro);
			    	   
			    	   emprestimo.mostrarInfo();
			       }else {
			    	   System.out.println("Nenhum livro alugado!");
			       }
			       
			       System.out.println();
					System.out.print("Deseja devolver algum livro ?(y/n) ");
					char resp2 = sc.next().charAt(0);
					if(resp2 == 'y'){
				    	   System.out.println("Qual livro deseja devolver ?   :");
				    	   sc.next();
				    	   String nomeLivro = sc.nextLine();
				    	   
				    	   System.out.println("Informe o nome do Autor   :");
				    	   String autorLivro = sc.nextLine();
				    	   
				    	   livro = new Livro(nomeLivro, autorLivro);
				    	   emprestimo = new Emprestimo(locatario, livro);
				    	   
				    	   emprestimo.mostrarInfo();
				    	      	   
					}
				    			 
			 	
			       sc.close();
			
	}

}
