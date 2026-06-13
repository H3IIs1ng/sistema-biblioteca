package src.atividade1_heranca;

public class Estudante extends UsuarioBiblioteca {
    
    public Estudante(String nome) {
        super(nome); // Chama o construtor do pai
    }


    @Override
    public double calcularMulta(int diasAtraso) {
        return 0.0; 
    }
}
