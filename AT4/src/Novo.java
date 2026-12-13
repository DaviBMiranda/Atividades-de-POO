public class Novo extends Imovel {

    private double adicional;

    public Novo(String endereco, double preco, double adicional) {
        super(endereco, preco);
        this.adicional = adicional;
    }

    public double getAdicional() {
        return adicional;
    }

    public void setAdicional(double adicional) {
        this.adicional = adicional;
    }

    public double getPrecoFinal() {
        return getPreco() + adicional;
    }

    public void imprimirNovo() {
        System.out.println("Adicional: R$" + adicional);
        System.out.println("Preço final: R$" + getPrecoFinal());
    }

}
