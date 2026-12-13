public class Amonia extends Substancia_Pura {

    @Override
    public void PontoDeEbulicao(double temperatura) {
        System.out.println("Ponto de ebulição da amônia: " + temperatura + " °C");
    }

    @Override
    public void PontoDeFusao(double temperatura) {
        System.out.println("Ponto de fusão da amônia: " + temperatura + " °C");
    }
}
