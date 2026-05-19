package br.com.fiap.banco.service;

public class MenuService {
    public String imprimirMenu(){
        return "\n** Digite 1 para criar uma conta e efetuar deposito.\n\n" +
               "** Digite 0 para criar uma conta sem valor para deposito.\n\n" +
                "** Digite 2 para encerrar o programa.";
    }

    public String sacarOuDepositarMenu(){
        return "\n** Digite 1 para sacar!\n" +
                "** Digite 0 para depositar!\n" +
                "** 2 Parar Operação";
    }



}
