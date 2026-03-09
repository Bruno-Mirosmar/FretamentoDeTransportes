public class ProcessadorDeEntregas {

    public void finalizarEntrega(Transporte transporte, double peso){

        double custo = transporte.calcularFrete(peso);

        System.out.println("Finalizando entrega. Custo do frete: R$ " + custo);
    }

}