public class PagamentoCartao extends Pagamento{

    @Override
    public String efetuarPagamento() {
        return"Aproxime ou insira o cartão \n" + super.efetuarPagamento();
    }
}
