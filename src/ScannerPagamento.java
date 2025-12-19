import java.util.Scanner;
public class ScannerPagamento{
    Scanner sc = new Scanner(System.in);

    public void lerDados(Pagamento pagamento){
        System.out.println("Digite o seu saldo: ");
        pagamento.setSaldo(sc.nextDouble());

        System.out.println("Digite o valor do pagamento: ");
        pagamento.setValor(sc.nextDouble());
    }

    public void lerBoleto(Pagamento boleto){
        System.out.println("Em quantas deseja parcelar: ");
        boleto.setQuantidade(sc.nextInt());
    }
}
