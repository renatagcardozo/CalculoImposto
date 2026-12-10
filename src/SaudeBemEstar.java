public class SaudeBemEstar implements Imposto {
    private float preco;
    private float aliquota = 0.015f;

    public SaudeBemEstar(float preco) {
        this.preco = preco;
    }
    @Override
    public float calcularImposto(){
        return preco * aliquota;
    }

}
