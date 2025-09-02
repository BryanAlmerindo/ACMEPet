package dados;

public class Ave extends Pet {
    private boolean voa;

    public Ave(int codigo, String nome, double valorBase, boolean voa) {
        super(codigo, nome, valorBase);
        this.voa = voa;
    }

    @Override
    public double calculaValor() {
        if (voa == true) {
            return getValorBase() + (getValorBase() * 0.3);
        }
        return super.getValorBase();
    }

    public String toString() {
        return super.getCodigo() + " - " + super.getNome() + " - " + super.getValorBase() + " - " + voa;
    }

    public boolean getVoa() {
        return voa;
    }
}
