package br.com.fiap.banco.view;

import br.com.fiap.banco.model.Conta;
import br.com.fiap.banco.service.MenuService;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        MenuService menu = new MenuService();

        System.out.println(menu.imprimirMenu());
        int inputOpcao = sc.nextInt();

        while (inputOpcao != 2) {

            switch (inputOpcao) {

                case 1:
                    System.out.println("Digite numero da conta: ");
                    int numeroConta = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Digite nome do titular: ");
                    String nomeTitularConta = sc.nextLine();
                    System.out.println("Digite o valor do deposito: ");
                    double saldoConta = sc.nextDouble();
                    Conta contaComDeposito = new Conta(numeroConta, nomeTitularConta, saldoConta);
                    System.out.println(menu.sacarOuDepositarMenu());
                    int operacaoOpcao = sc.nextInt();

                    while (operacaoOpcao != 2) {
                        switch (operacaoOpcao) {
                            case 1:
                                System.out.println("Digite valor para sacar: ");
                                double saqueConta = sc.nextDouble();

                                if (contaComDeposito.verificarSaladoSaque(saqueConta)) {
                                    contaComDeposito.sacar(saqueConta);
                                    System.out.println("Informações atualizadas após saque\n");
                                    System.out.println(contaComDeposito.atualizarInformacoes());
                                } else {
                                    System.out.printf("Sem saldo para saque! Voce possui %.2f e quis sacar %.2f", contaComDeposito.getSaldo(), saqueConta);
                                }

                                System.out.println(menu.sacarOuDepositarMenu());
                                operacaoOpcao = sc.nextInt();
                                break;
                            case 0:
                                System.out.println("Insira valor para efetuar o deposito: ");
                                double depositoConta = sc.nextDouble();
                                contaComDeposito.depositar(depositoConta);
                                System.out.println("Informações atualizadas após saque\n");
                                System.out.println(contaComDeposito.atualizarInformacoes());
                                System.out.println(menu.sacarOuDepositarMenu());
                                operacaoOpcao = sc.nextInt();
                                break;
                            case 2:
                                operacaoOpcao = 2;
                                break;
                        }
                    }

                    System.out.println(menu.imprimirMenu());
                    inputOpcao = sc.nextInt();
                    break;
                case 0:
                    System.out.println("Digite numero da conta: ");
                    numeroConta = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Digite nome do titular: ");
                    nomeTitularConta = sc.nextLine();
                    Conta contaSemDeposito = new Conta(numeroConta, nomeTitularConta);
                    System.out.println(menu.sacarOuDepositarMenu());
                    operacaoOpcao = sc.nextInt();

                    while (operacaoOpcao != 2) {
                        switch (operacaoOpcao) {
                            case 1:
                                System.out.println("Digite valor para sacar: ");
                                double saqueConta = sc.nextDouble();

                                if (contaSemDeposito.verificarSaladoSaque(saqueConta)) {
                                    contaSemDeposito.sacar(saqueConta);
                                    System.out.println("Informações atualizadas após saque\n");
                                    System.out.println(contaSemDeposito.atualizarInformacoes());
                                } else {
                                    System.out.printf("Sem saldo para saque! Voce possui %.2f e quis sacar %.2f", contaSemDeposito.getSaldo(), saqueConta);
                                }

                                System.out.println(menu.sacarOuDepositarMenu());
                                operacaoOpcao = sc.nextInt();
                                break;
                            case 0:
                                System.out.println("Insira valor para efetuar o deposito: ");
                                double depositoConta = sc.nextDouble();
                                contaSemDeposito.depositar(depositoConta);
                                System.out.println("Informações atualizadas após saque\n");
                                System.out.println(contaSemDeposito.atualizarInformacoes());
                                System.out.println(menu.sacarOuDepositarMenu());
                                operacaoOpcao = sc.nextInt();
                                break;
                            case 2:
                                operacaoOpcao = 2;
                                break;
                        }
                    }
                    System.out.println(menu.imprimirMenu());
                    inputOpcao = sc.nextInt();
                    break;
                default:
                    System.out.println("Opção invalida!");
            }
        }
    }


}
