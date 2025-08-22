package util;
import java.time.LocalDate;

import dados.Locatario;
import entities.Livro;


public class Emprestimo {
			
			private Locatario usuario;
			private Livro livro;
			private LocalDate dataEmprestimo;
			private LocalDate dataDevolucao;
			
			
			
			public Emprestimo ( Locatario usuario, Livro  livro) {
				if (livro.isDisponivel()) {
				this.usuario = usuario;
				this.livro = livro;
				this.dataEmprestimo = LocalDate.now();
				this.dataDevolucao  = dataEmprestimo.plusDays(14);
				livro.emprestar();
			}else{
				System.out.println("O livro '" + livro.getTitulo() + "já está emprestado!");
			   }
			}
			
			public void mostrarInfo () {
				if( livro != null ) {
				System.out.println("Usuário:" + usuario.getNome());
		        System.out.println("Livro:" + livro.getTitulo());
		        System.out.println("Autor:" + livro.getAutor());
		        System.out.println("Data de Empréstimo:" + dataEmprestimo);
		        System.out.println("Data de Devolução:" + dataDevolucao);
				   }
				}	
				public void devolver() {
			        livro.devolver();
			        System.out.println("Livro devolvido!");
			    
			
			}
	 }	

