package tech.buildrun.sistemabancario;

import java.util.Scanner;

public class ContaCorrente {
    private String cpf;
    private String nomeCompleto;
    private double saldo;


    public ContaCorrente(String cpf, String nomeCompleto){
        this.cpf = cpf;
        this.nomeCompleto = nomeCompleto;
        this.saldo = 0.0;
    }

    public void sacar(double valor){
        if (this.saldo == 0 || this.saldo < valor){
            System.out.println("Saldo insuficiente na conta");

        }else{
            System.out.println("Valor de " + valor + "R$ sacado com sucesso.");
            this.saldo -= valor;
        }

    }

    public void depositar(double valor){

        System.out.println("Valor de " + valor + "R$ depositado com sucesso.");
        this.saldo += valor;
    }

    public void transferir(double valor, ContaCorrente destino){
        if (this.saldo == 0 || this.saldo < valor){
            System.out.println("Saldo insuficiente na conta");

        }else{
            destino.saldo += valor;
            this.saldo = this.saldo - valor;
            System.out.println("Valor de " + valor + "R$ transferido com sucesso para " + destino.nomeCompleto);
        }

    }

    public double verSaldo(){
        System.out.println("Saldo da conta do " + this.nomeCompleto + " : R$ " + this.saldo);
        return this.saldo;
    }
}
