public class Pagamento {

    protected double valor;
    protected double saldo;
    protected int quantidade;

    public String efetuarPagamento(){
        if(getSaldo() < getValor()){
            throw new RuntimeException("Saldo insuficiente !");
        } else
            return "Pagamento efetuado com sucesso !";
    }

    public String confirmarPagamento(){
        return "Pagamento efetuado com sucesso !";
    }

    public String jurosBoleto(){
        if(getQuantidade() < 6 && getQuantidade() > 7){
         return "Pagamento efetuado com sucesso ! \n Juros de 5% aplicado";
        } else
            return "Pagamento efetuado com sucesso ! \n Juros de 12% aplicado";
    }

    public void setValor(double valor){
        this.valor = valor;
    }

    public double getValor(){
        return valor;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
}
