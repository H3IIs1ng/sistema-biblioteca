package src.atividade2_heranca;

public class Usuario {
    private String nome;
    
    // COMPOSIÇÃO: O usuário possui uma regra, ele não herda dela.
    private RegraMulta regraMulta; 

    // Injeção de dependência pelo construtor
    public Usuario(String nome, RegraMulta regraMulta) {
        this.nome = nome;
        this.regraMulta = regraMulta;
    }

    // Método  que permite alterar o comportamento em tempo de execução
    public void setRegraMulta(RegraMulta novaRegra) {
        this.regraMulta = novaRegra;
    }

    public double obterValorMulta(int dias) {
        return regraMulta.calcular(dias); // Delegação de responsabilidade
    }

    public String getNome() {
        return nome;
    }
}
