public class Agua extends Substancia_Pura {

    @Override
    public void PontoDeEbulicao(double temperatura) {
        System.out.println("Ponto de ebulição da água: " + temperatura + " °C");
    }

    @Override
    public void PontoDeFusao(double temperatura) {
        System.out.println("Ponto de fusão da água: " + temperatura + " °C");
    }
}
