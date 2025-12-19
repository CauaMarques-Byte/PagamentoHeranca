public class PagamentoBoleto extends Pagamento{

    @Override
    public String efetuarPagamento() {
        return "Pagamento Boleto \n" + super.efetuarPagamento();
    }
}
