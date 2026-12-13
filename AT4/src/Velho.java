public class Velho extends Imovel {

    private double desconto;

    public Velho(String endereco, double preco, double desconto) {
        super(endereco, preco);
        this.desconto = desconto;
    }

    public double getDesconto() {
        return desconto;
    }

    public void setDesconto(double desconto) {
        this.desconto = desconto;
    }

    public double getPrecoFinal() {
        return getPreco() - desconto;
    }

    public void imprimirDesconto() {
        System.out.println("Desconto: R$" + desconto);
        System.out.println("Preço final: R$" + getPrecoFinal());
    }

}
