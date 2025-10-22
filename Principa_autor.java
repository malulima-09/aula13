package Rel_classe;

public class Principa_autor {

	public static void main(String[] args) {

		Autor autor = new Autor("Machado de Assis");
		Livro livro = new Livro("O espelho ", autor);

		System.out.println(livro.getTitulo() + "escrito pelo autor " + livro.getAutor().getNome());

	}
}