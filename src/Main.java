import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args)  {
        //cliente
        Scanner sc = new Scanner(System.in);
        Cliente cliente = new Cliente();
        System.out.print("Digite seu nome: ");
        cliente.setNome(sc.next());
        System.out.print("Digite seu cpf: ");
        cliente.setCpf(sc.next());
        System.out.print("Digite seu cnpj: ");
        cliente.setCnpj(sc.next());

        System.out.println("NOME: " + cliente.getNome());
        System.out.println("CPF: " + cliente.getCpf());
        System.out.println("CNPJ: " + cliente.getCnpj());



        //conta bancaria
        ContaBancaria contabancaria = new ContaBancaria();
        System.out.println("quanto voce deseja depositar: ");
        contabancaria.depositar(sc.nextDouble());
        System.out.println("quanto voce deseja sacar: ");
        contabancaria.sacar(sc.nextDouble());
        System.out.println("seu saldo atual é de: R$" + contabancaria.getSaldo());



        //Conta Especial
        ContaEspecial contaEspecial = new ContaEspecial();
        System.out.println("quanto voce deseja depositar: ");
        contaEspecial.depositar(sc.nextDouble());
        System.out.println("quanto voce deseja sacar: ");
        contaEspecial.sacar(sc.nextDouble());
        System.out.println("saldo atual apo: " + contaEspecial.aplicarJuros());









    }
}
