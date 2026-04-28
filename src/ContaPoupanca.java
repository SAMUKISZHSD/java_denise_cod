
import entities.Contas;

public class ContaPoupanca extends Conta {

    // campo tx. juros
    private Double taxaJuros;

    public ContaPoupanca() {
        super();
    }
    
    // construtor com os argumentos
    public ContaPoupanca(Integer numero, String titular, Double saldo, Double taxaJuros) {
        super(numero, titular, saldo);
        this.taxaJuros = taxaJuros;

    }
    
    //getters setters
    public Double getTaxaJuros() {
        return taxaJuros;
    }
    
    public void setTaxaJuros (Double taxaJuros) {
        this.taxaJuros = taxaJuros;
    }

    public void atualizaSaldo() {
        saldo += saldo * taxaJuros;
    }

    public Double getSaldo () {
        return saldo;

    }
    
    @Override
    public void saque(double quantia) {
        saldo -= quantia + 5.0;
    }

    public void deposito(double quantia) {
        saldo += quantia;
    }
}