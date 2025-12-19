//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    ScannerPagamento sc = new ScannerPagamento();
    Pagamento pix = new PagamentoPix();
    Pagamento cartao = new PagamentoCartao();
    Pagamento boleto = new PagamentoBoleto();

        System.out.println("------------------------Pix--------------------");
        sc.lerDados(pix);
        System.out.println(pix.efetuarPagamento());

        System.out.println("----------------------Cartão-------------------");
        sc.lerDados(cartao);
        System.out.println(cartao.efetuarPagamento());

        System.out.println("----------------------Boleto-------------------");
        sc.lerBoleto(boleto);
        System.out.println(boleto.jurosBoleto());


    }
}