package application;

import java.util.Locale;
import java.util.Scanner;

import Entities.Conta;

public class Program {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		Conta conta;

		System.out.print("Entre com o número da conta : ");
		int numero = sc.nextInt();
		System.out.print("Entre com o nome do titular: ");
		sc.nextLine();
		String titular = sc.next();
		System.out.print("Entre com o número da conta: ");
		System.out.print("Haverá depósito inicial? (s / n): ");
		char response = sc.next().charAt(0);
		if (response == 's') {

			System.out.print("Entre com o valor do depósito inicial: ");
			double depositoInicial = sc.nextDouble();
			conta = new Conta(numero, titular, depositoInicial);
		} else {
			conta = new Conta(numero, titular);
		}

		System.out.println();
		System.out.println("Dados da conta: ");
		System.out.println(conta);

		System.out.println();
		System.out.print("Entre com um valor de depósito: ");
		double valorDeposito = sc.nextDouble();
		conta.deposito(valorDeposito);
		System.out.println("Dados da conta atualizados:");
		System.out.println(conta);
		
		System.out.println();
		System.out.print("Entre com um valor de saque: ");
		double valorSaque = sc.nextDouble();
		conta.saque(valorSaque);
		System.out.println("Dados da conta atualizados:");
		System.out.println(conta);
		
		sc.close();

	}

}
