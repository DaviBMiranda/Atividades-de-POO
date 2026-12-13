public class Assaalriado extends Empregado {

    private double salario;

    public Assaalriado(String nome, String sobrenome, String cpf,
                       double salario) {
        super(nome, sobrenome, cpf);
        this.salario = salario;
    }

    @Override
    public double vencimento() {
        return salario;
    }
}
