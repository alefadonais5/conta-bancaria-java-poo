package contabancaria;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Digite depósito inicial:");
        Scanner input = new Scanner(System.in);
        Conta conta = new Conta(input.nextDouble());

        int opcao;

        do {

            System.out.println("1 - Consultar saldo\n2 - depósito \n3 - saque \n4 - boleto \n5 - consultar cheque especial \n6 - verificar uso do cheque especial \n7 - sair");
            opcao = input.nextInt();
            switch (opcao) {
                case 1:
                    System.out.println("Saldo atual:" + conta.consultarSaldo());
                    break;
                case 2:
                    System.out.println("Digite o valor para deposito: ");
                    conta.depositar(input.nextDouble());
                    break;
                case 3:
                    System.out.println("Digite o valor para saque: ");
                    conta.sacar(input.nextDouble());
                    break;
                case 4:
                    System.out.println("Digite o valor para boleto: ");
                    conta.pagarBoleto(input.nextDouble());
                    break;
                case 5:
                    System.out.println("Saldo do cheque especial: " + conta.getLimiteChequeEspecial());
                    break;
                case 6:
                    if (conta.verificarUsoChequeEspecial()) {
                        System.out.println("Usando cheque especial.\nLimite disponível:" + conta.getLimiteChequeEspecial());
                    }else {
                        System.out.println("Não está usando cheque especial");
                    }
                    break;
                default:
                    System.out.println("Opção inválida");
            }
        }while (opcao != 7);
    }
}

