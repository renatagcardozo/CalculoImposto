public class Alimentacao implements Imposto {
    private float preco;
    private float aliquota = 0.01f;

    public Alimentacao(float preco) {
        this.preco = preco;
    }
        @Override
        public float calcularImposto(){
            return preco * aliquota;
        }

    }

