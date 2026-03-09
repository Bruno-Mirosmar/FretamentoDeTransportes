public class Main {

    public static void main(String[] args) {

        ProcessadorDeEntregas proc = new ProcessadorDeEntregas();

        Transporte caminhao = new Caminhao();
        Transporte navio = new Navio();

        proc.finalizarEntrega(caminhao, 10);
        proc.finalizarEntrega(navio, 10);

    }

}