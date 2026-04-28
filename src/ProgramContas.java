package application;
import entities.Conta;
import entities.ContaEmpresa;
import entities.ContaPoupanca;

public class ProgramContas {

	public static void main(String[] args) {

		Conta cont1 = new Conta(1001, "Elias", 100.0)
		cont1.saque(200.0);
		System.out.println(cont1.getSaldo());

		Conta cont2 = new ContaPoupanca(1001, "Elias", 100.0)
		cont2.saque(200.0);
		System.out.println(cont2.getSaldo());

		Conta cont = new Conta(1001, "Elias", 0.0)
        ContaEmpresa contemp = new ContaEmpresa(1002, "Maria", 0.0, 500.0)
	    
		//UPCASTING (pegar um objeto do tipo ContaEmpressa)
		Conta cont1 = contemp;
		Conta cont2 = new ContaEmpresa(1033, "Ted", 0.0, 200.0);
        Conta cont3 = new ContaPoupanca(1004, "Ana", 0.0, 0.01);
	    

		//DOWNCASTING
		cont2.
		ContaEmpresa cont4 = (ContaEmpresa)cont2;
		cont4.emprestimo(100.0);

		ContaEmpresa cont5 = (ContaEmpresa)cont3;

		//Downcasting com instanceof para verificação:
		if (cont3 instanceof ContaEmpresa) {
			ContaEmpresa cont5 = (ContaEmpresa)cont3;
			cont5.emprestimo(200.0);
			System.out.println("Empréstimo!");
			
		}
		if (cont3 instanceof ContaPoupanca) {
			ContaPoupanca cont5 = (ContaPoupanca)cont3;
			cont5.atualizaSaldo();
			System.out.println("Atualização!");
			
		}

	
	}



}
