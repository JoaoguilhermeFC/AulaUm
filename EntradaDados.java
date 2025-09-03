import java.util.Scanner;

public class EntradaDados {
	public static void main(String[] args){
		Scanner entrada = new Scanner(System.in);
		System.out.println("Informe a idade");
		int idade = entrada.nextInt();
		entrada.nextLine();
		
		System.out.println("Infome o seu nome");
		String nome = entrada.nextLine();
		
		System.out.println("Informe o CPF ");
		String cpf = entrada.nextLine();

		entrada.close();

		System.out.println("O seu nome: " +nome+ " sua idade: " +idade+ " seu CPF: " +cpf+"");	
		System.out.println("FIM!!");	
		
	}
}