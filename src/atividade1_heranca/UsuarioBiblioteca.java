package src.atividade1_heranca;

public class UsuarioBiblioteca {
    private String nome;

    public UsuarioBiblioteca(String nome) {
        this.nome = nome;
    }

    public double calcularMulta(int diasAtraso) {
        return diasAtraso * 2.00; // R$ 2,00 por dia padrão para todos
    }

    public String getNome() {
        return nome;
    }
}
