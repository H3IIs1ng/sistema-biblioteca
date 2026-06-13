package src.atividade2_heranca;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SIMULAÇÃO 2: BAIXO ACOPLAMENTO (COMPOSIÇÃO) ===\n");

        // Criando os usuários e injetando seus comportamentos dinamicamente
        Usuario aluno = new Usuario("Rodrigo Moraes", new MultaIsenta());
        Usuario professor = new Usuario("Professor Gerson", new MultaPadrao());

        System.out.println("Multa do Aluno " + aluno.getNome() + " (5 dias): R$ " + aluno.obterValorMulta(5));
        System.out.println("Multa do Professor " + professor.getNome() + " (5 dias): R$ " + professor.obterValorMulta(5));
        
        System.out.println("\n[LOG] Mudando a regra do aluno em tempo de execução...");
        aluno.setRegraMulta(new MultaPadrao());

        System.out.println("Nova multa do ex-aluno " + aluno.getNome() + " (5 dias): R$ " + aluno.obterValorMulta(5));
    }
}
