package agenciaBanco;

import java.util.Scanner;

public class Banco {
    private conta contaCliente;
    Scanner teclado = new Scanner(System.in);
    boolean sistema = true;

    public Banco(){
        this.contaCliente = null;
    }

    public void iniciar(){
        InterfaceBanco();
    }

    public void InterfaceBanco(){
        while(sistema){
            System.out.println("Bem vindo ao Banco Java!");
            if(contaCliente == null){
                System.out.println("Notamos que voce não possui uma conta no nosso banco java");
                System.out.println("Deseja Criar uma conta?");
                System.out.println("[1] - sim");
                System.out.println("[2] - não");
                int opcao = teclado.nextInt();
                if(opcao == 1){
                    System.out.println("Digite seu nome:");
                    String nome = teclado.next();
                    System.out.println("Digite o saldo inicial:");
                    double saldo = teclado.nextDouble();
                    System.out.println("A conta é especial? (true/false)");
                    boolean especial = teclado.nextBoolean();
                    contaCliente = new conta(nome, saldo, especial);
                    System.out.println("Conta criada com sucesso!");
                }else{
                    System.out.println("Obrigado por visitar o Banco Java. Volte sempre!");
                    sistema = false;
                    break;
                }
            }else{
                System.out.println("O que deseja fazer hoje, " + contaCliente.getNome() + "?");
                
                System.out.println("[1] - Ver saldo");
                System.out.println("[2] - efetuar saque");
                System.out.println("[3] - Depositar valor");
                System.out.println("[4] - detalhes da conta");
                System.out.println("[5] - Sair");
                int escolha = teclado.nextInt();
                switch (escolha) {
                    case 1:
                        System.out.println("Seu saldo é: " + contaCliente.getSaldo());
                        break;
                    case 2:
                        System.out.println("Digite o valor do saque:");
                        double valorSaque = teclado.nextDouble();
                        sacar(valorSaque);
                        break;
                    case 3:
                        System.out.println("Digite o valor do deposito:");
                        double valorDeposito = teclado.nextDouble();
                        depositar(valorDeposito);
                        break;
                    case 4:
                        System.out.println("Nome registrado: " + contaCliente.getNome());
                        System.out.println("Saldo atual: " + contaCliente.getSaldo());
                        System.out.println("Seu credito é: " + contaCliente.getCheque());
                        System.out.println("Usa credito especials: " + contaCliente.getEspecial());
                        break;
                    case 5:
                        System.out.println("Obrigado por visitar o Banco Java. Volte sempre!");
                        sistema = false;
                        break;
                    default:
                        break;
                }
            }
        }
    }

    public void sacar(double valorSaque){
        if(valorSaque <= contaCliente.getSaldo()){
            contaCliente.setSaldo(contaCliente.getSaldo() - valorSaque);
            System.out.println("Saque realizado com sucesso! Novo saldo: " + contaCliente.getSaldo());
        } else {
            System.out.println("Saldo insuficiente para saque.");
        }
    }

    public void depositar(double valorDeposito){
        contaCliente.setSaldo(contaCliente.getSaldo() + valorDeposito);
        System.out.println("Deposito realizado com sucesso! Novo saldo: " + contaCliente.getSaldo());
    }
}
