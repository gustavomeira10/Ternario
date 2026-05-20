package Ternario;

import java.util.Scanner;

public class SwitchCase1 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		double num1, num2, resultado = 0;
		int operação = 0;
		System.out.println("===CALCULADORA INTELIGENTE===");
		System.out.println("informe o primeiro numero");
		num1 = ler.nextDouble();
		System.out.println("informe o segundo numero");
		num2 = ler.nextDouble();
		System.out.println("informe a operação");
		System.out.println("1 -soma (+)");
		System.out.println("2 -subtração (-)");
		System.out.println("3 -multiplicação (*)");
		System.out.println("4 -divisão (/)");
		ler.nextDouble();
		ler.close();
		switch (operação) {
		case 1:
			System.out.println("num1+num2 é:" + resultado);
			break;

		case 2:
			System.out.println("num1-num2 é:" + resultado);
			break;

		case 3:
			System.out.println("num1*num2 é:" + resultado);
			break;

		case 4:
			System.out.println("num1/num2 é" + resultado);
			break;

		default:
			System.out.println("informe uma operação válida");

		}
	}
}
