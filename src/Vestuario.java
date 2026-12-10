public class Vestuario implements Imposto {
    private float preco;
    private float aliquota = 0.025f;

    public Vestuario(float preco) {
        this.preco = preco;
    }
    @Override
    public float calcularImposto(){
        return preco * aliquota;
    }

}