public class Cultura implements Imposto {
    private float preco;
    private float aliquota = 0.04f;

    public Cultura(float preco) {

        this.preco = preco;
    }
    @Override
    public float calcularImposto(){
        return preco * aliquota;
    }

}
