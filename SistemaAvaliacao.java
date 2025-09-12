import java.util.Scanner;

public class SistemaAvaliacao {
    
    
    public static double calcularMediaTurma(double[] notas) {
        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        return soma / notas.length;
    }
    
    
    public static void imprimirResultados(double[] notas) {
        System.out.println("\n=== RESULTADOS DOS ESTUDANTES ===");
        
        for (int i = 0; i < notas.length; i++) {
            String status = (notas[i] >= 7.0) ? "APROVADO" : "RECUPERAÇÃO";
            System.out.printf("Estudante %d: Nota = %.2f - %s%n", 
                             (i + 1), notas[i], status);
        }
        
        
        System.out.println("\n=== ESTUDANTES EM RECUPERAÇÃO ===");
        boolean temRecuperacao = false;
        
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] < 7.0) {
                System.out.printf("Estudante %d: Nota = %.2f%n", (i + 1), notas[i]);
                temRecuperacao = true;
            }
        }
        
        if (!temRecuperacao) {
            System.out.println("Nenhum estudante precisa de recuperação!");
        }
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        
        System.out.print("Digite o número de estudantes: ");
        int numEstudantes = scanner.nextInt();
        
        
        if (numEstudantes <= 0) {
            System.out.println("Número de estudantes deve ser maior que zero!");
            scanner.close();
            return;
        }
        
        
        double[] notas = new double[numEstudantes];
        
        
        System.out.println("\nDigite as notas dos estudantes:");
        for (int i = 0; i < numEstudantes; i++) {
            System.out.printf("Nota do estudante %d: ", (i + 1));
            notas[i] = scanner.nextDouble();
            
            
            if (notas[i] < 0 || notas[i] > 10) {
                System.out.println("Nota inválida! Deve estar entre 0 e 10.");
                i--; 
            }
        }
        
        
        double mediaTurma = calcularMediaTurma(notas);
        System.out.printf("\nMédia da turma: %.2f%n", mediaTurma);
        
       
        imprimirResultados(notas);
        
        scanner.close();
    }
}
