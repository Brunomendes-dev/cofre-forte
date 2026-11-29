package br.com.banco.main;

import br.com.banco.model.Agencia;
import br.com.banco.model.Cliente;
import br.com.banco.model.ContaBancaria;

public class MainTeste {
    public static void main(String[] args) {
        // 1. Dois clientes diferentes com o MESMO CPF
        Cliente c1 = new Cliente("123.456.789-00", "Maria Silva", "maria@email.com");
        Cliente c2 = new Cliente("123.456.789-00", "Maria S. Souza", "maria.souza@email.com");

        // 2. Teste de igualdade (RN02)
        if (c1.equals(c2)) {
            System.out.println("Os clientes sao IGUAIS (mesmo CPF).");
        } else {
            System.out.println("Os clientes sao DIFERENTES.");
        }
        System.out.println(c1);

        // 3. Conta com saldo de 50.0
        ContaBancaria conta = new ContaBancaria("0001-5", c1, 50.0);

        // 4. Saque de 50.0 deve ser negado por causa da taxa
        boolean sacou = conta.sacar(50.0);
        System.out.println("Saque de 50.0 realizado? " + sacou);
        System.out.println("Saldo atual: " + conta.getSaldo());

        // 5. Total de contas abertas
        System.out.println("Banco: " + Agencia.NOME_BANCO);
        System.out.println("Total de contas abertas: " + Agencia.getTotalContasAbertas());
    }
}
