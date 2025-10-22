package Rel_classe;

public class Principal_departamento {
	
	public static void main(String[] args) {
		Departamento departamento = new Departamento("Administração");
		Empresa empresa = new Empresa("X", departamento);

		System.out.println("A empresa é: " + empresa.getNome() + "\nDepartamento: " + departamento.getNome());
	}
}