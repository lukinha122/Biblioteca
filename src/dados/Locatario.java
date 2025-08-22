package dados;

public class Locatario {
            
	   private String nome ;
	   private int id;
			
	   	public Locatario(String nome, int id) {
		this.nome = nome;
		this.id = id;
	}



		public String getNome() {
			return nome;
		}



		public void setNome(String nome) {
			this.nome = nome;
		}



		public int getId() {
			return id;
		}
	   	
		
		public void emprestarLivro() {
			System.out.println(nome + "está emprestando um livro.");
		}
	   
	   
	   
			   
	
}
