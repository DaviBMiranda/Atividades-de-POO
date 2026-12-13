//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Substancia_Pura agua = new Agua();
        Substancia_Pura amonia = new Amonia();
        Substancia_Pura alcool = new Alcool();

        agua.PontoDeEbulicao(100.0);
        agua.PontoDeFusao(0.0);

        System.out.println();

        amonia.PontoDeEbulicao(-33.34);
        amonia.PontoDeFusao(-77.73);

        System.out.println();

        alcool.PontoDeEbulicao(78.4);
        alcool.PontoDeFusao(0.0);
    }
}