package tech.buildrun.sistemabancario;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ContaCorrente contaWendel = new ContaCorrente("099.805.243-40", "Wendel Gabriel");
        ContaCorrente contaVinicius = new ContaCorrente("019.233.345-64", "Vinicius");

        contaWendel.depositar(100);
        contaWendel.verSaldo();
        contaWendel.sacar(20);
        contaWendel.verSaldo();
        System.out.println("----------------");
        contaVinicius.depositar(200);
        contaVinicius.verSaldo();
        contaVinicius.sacar(80);
        contaVinicius.verSaldo();

        System.out.println("-------------");
        contaVinicius.transferir(60, contaWendel);
        contaWendel.verSaldo();
        contaVinicius.verSaldo();
    }
}
