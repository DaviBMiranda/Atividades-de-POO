public class Alcool extends Substancia_Pura {

    @Override
    public void PontoDeEbulicao(double temperatura) {
        System.out.println("Ponto de ebulição do álcool: " + temperatura + " °C");
    }

    @Override
    public void PontoDeFusao(double temperatura) {
        System.out.println("Ponto de fusão do álcool: " + temperatura + " °C");
    }
}
