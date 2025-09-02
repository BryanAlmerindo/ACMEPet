package dados;

public class Mamifero extends Pet {

    private double peso;
    private Pelo pelo;

    public Mamifero(int codigo, String nome, double valorBase, double peso, Pelo pelo) {
        super(codigo, nome, valorBase);
        this.peso = peso;
        this.pelo = pelo;
    }

    public double getPeso() {
        return peso;
    }

    public Pelo getPelo() {
        return pelo;
    }

    @Override
    public double calculaValor() {
        if (pelo == Pelo.CURTO) {
            return getValorBase() + (getValorBase() * 0.1);
        } else if (pelo == Pelo.MEDIO) {
            return getValorBase() + (getValorBase() * 0.2);
        } else {
            return getValorBase() + (getValorBase() * 0.6);
        }
    }

    public String toString() {
        return super.getCodigo() + " - " + super.getNome() + " - " + super.getValorBase() + " - " + peso + " - " + pelo;
    }
}