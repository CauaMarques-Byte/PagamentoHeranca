public class PagamentoPix extends Pagamento{

    @Override
    public String efetuarPagamento() {
        return "Escaneie o QrCode Abaixo \n" + super.efetuarPagamento();
    }
}
