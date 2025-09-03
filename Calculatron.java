import java.util.Scanner;

public class Calculatron{
	public static void main (String[] args){
		Scanner entrada = new Scanner(System.in);
		System.out.println("Informe o primeiro numero: ");
		double n1 = entrada.nextDouble();

		System.out.println("Informe o segundonumero: ");
		double n2 = entrada.nextDouble();
		entrada.nextLine();

		System.out.println("Escolha entre as segintes operações: + (soma) - {subtracao) * (multiplicacao) e / (divisao)");
		String op = entrada.next();
		
		entrada.close();		

		if(op.equals("+") || op.equals("-") || op.equals("*") || op.equals("/") ){

			if(op.equals("+")){
				double resul = n1 + n2;
				System.out.println("O resultado e: " +resul+ "");
			}
			if(op.equals("-")){
				double resul = n1 - n2;
				System.out.println("O resultado e: " +resul+ "");
			}
			if(op.equals("*")){
				double resul = n1 * n2;
				System.out.println("O resultado e: " +resul+ "");
			}
			if(n2!=0){
				if(op.equals("/")){
					double resul = n1 / n2;
					System.out.println("O resultado e: " +resul+ "");
				}
			} else {
				System.out.println("Segundo numero invalido ");
			}

		} else {
			System.out.println("Informe uma operação valida ");
		}

	}
}