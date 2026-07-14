package contoBancario;

public class ContoBancario2 {
	public double saldo;
	public double saldoIniziale;
	public double importo; 
	public int interesse;
	public double saldoInteresse;
	
	
	public void saldoIniziale() {
		
		System.out.println("Saldo iniziale: " + saldoIniziale);
		saldo=saldoIniziale;
		
	}
	
	public void versamenti() {
		saldo = saldo + importo;
		System.out.println("Saldo aggiornato: " + saldo);
		
	}
	
	public void prelievi() {
		saldo = saldo - importo;
		System.out.println("Saldo aggiornato: " + saldo);
	}
	
	public void saldoInteresse() {
		saldoInteresse = saldo + (saldo * interesse /100);
	}
}
