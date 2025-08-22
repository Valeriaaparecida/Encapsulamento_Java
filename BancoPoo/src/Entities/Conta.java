package Entities;

public class Conta {
	
	private int numero;
	public String titular;
	private double saldo;
	
	
	public Conta(int conta, String titular, double depositoInicial) {
		
		this.numero = conta;
		this.titular = titular;
		deposito(depositoInicial);
	}


	public Conta(int numero, String titular) {
		
		this.numero = numero;
		this.titular = titular;
	}
	
	
	
	public int getnumero() {
		return numero;
	}



	public String getTitular() {
		return titular;
	}


	public void setTitular(String titular) {
		this.titular = titular;
	}


	public double getSaldo() {
		return saldo;
	}


    public void deposito(double valor ) {
    	saldo += valor;
    }

	public void saque(double valor) {
	
		saldo -= valor + 5.0;
		
	}
	
	public String toString()
	{
	  return "Conta "
			  + numero
			  + " Titular: "
			  + titular
			  + ", Saldo: $ "
			  + String.format("%.2f", saldo);
	}

}
