package src.atividade2_heranca;

public class MultaPadrao implements RegraMulta {
    @Override
    public double calcular(int diasAtraso) {
        return diasAtraso * 2.00; // Regra padrão
    }
}
