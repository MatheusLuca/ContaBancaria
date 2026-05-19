package br.com.fiap.banco.model;

public class Conta {

    private int numero;
    private String nomeTitular;
    private double saldo;
    private final static double TAXA_SAQUE = 5.0;


    //Conta caso titular tenha valor para depositar
    public Conta (int numero, String nome , double deposito){
        this.numero = numero;
        nomeTitular = nome;
        this.saldo = deposito;

    }

    //Conta caso o titular não tenha valor para depositar saldo = 0
    // Nesse construtor o valor do saldo vai ser 0
    public Conta(int numero, String nome){
        this.numero = numero;
        nomeTitular = nome;
    }

    public int getNumero() {
        return numero;
    }

    public String getNomeTitular() {
        return nomeTitular;
    }

    public void setNomeTitular(String nomeTitular) {
        this.nomeTitular = nomeTitular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

   public boolean verificarSaladoSaque(double valorSacar){
        double valorSaque = this.saldo - valorSacar - TAXA_SAQUE;
        if( valorSaque >= 0.0){
            return true;
        }else{
            return false;
        }
    }

    public void sacar(double valorSacar){
        double saque = this.saldo - valorSacar - TAXA_SAQUE;
        setSaldo(saque);
    }

    public void depositar(double valorDeposito){
        this.saldo += valorDeposito;
    }

    public String atualizarInformacoes(){
        return """
                Titular: %s
                Numero da conta: %d
                Saldo: %.2f
                """.formatted(getNomeTitular(), getNumero(), getSaldo());
    }
}
