package src.atividade1_heranca;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SIMULAÇÃO 1: ACÓPLAMENTO FORTE (HERANÇA) ===\n");

        UsuarioBiblioteca prof = new UsuarioBiblioteca("Professor Gerson");
        Estudante aluno = new Estudante("Rodrigo Moraes");

        System.out.println("Multa do " + prof.getNome() + " (5 dias): R$ " + prof.calcularMulta(5));
        System.out.println("Multa do Estudante " + aluno.getNome() + " (5 dias): R$ " + aluno.calcularMulta(5));
        
        System.out.println("\n[AVISO] Se a classe pai mudar a regra, a classe filha pode quebrar.");
    }
}
