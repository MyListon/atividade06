package atividade06;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Exercicio2 {

	public static void main(String[] args) {

		// Inicialização do Scanner
        Scanner scanner = new Scanner(System.in);
        // Inicialização da Pilha usando Deque e ArrayDeque, conforme o modelo da aula
        Deque<String> pilhaDeLivros = new ArrayDeque<>();

        int opcao;

        do {
            System.out.println("\n==================================");
            System.out.println("               MENU                 ");
            System.out.println("==================================");
            System.out.println("1 - Adicionar Livro na Pilha");
            System.out.println("2 - Listar todos os Livros");
            System.out.println("3 - Retirar Livro da Pilha");
            System.out.println("0 - Sair");
            System.out.println("------------------------------------");
            System.out.print("Entre com a opção desejada: ");

            try {
                opcao = scanner.nextInt();
                scanner.nextLine(); // Limpar o buffer
            } catch (java.util.InputMismatchException e) {
                System.out.println("\nERRO: Opção inválida! Digite apenas números inteiros.");
                scanner.nextLine(); 
                opcao = -1; 
                continue; 
            }

            switch (opcao) {
                case 1:
                    // Adicionar Livro (push() - LIFO: Insere no topo da Pilha)
                    System.out.print("Digite o nome do Livro: ");
                    String nomeLivro = scanner.nextLine();
                    pilhaDeLivros.push(nomeLivro);
                    System.out.println("\nLivro adicionado!");
                    System.out.println("\n--- Pilha Atual ---");
                    listarPilha(pilhaDeLivros);
                    break;

                case 2:
                    // Listar Livros
                    if (pilhaDeLivros.isEmpty()) {
                        System.out.println("\nA Pilha está vazia!");
                    } else {
                        System.out.println("\n--- Lista de Livros na Pilha (Topo para Base) ---");
                        listarPilha(pilhaDeLivros);
                    }
                    break;

                case 3:
                    // Retirar Livro (pop() - LIFO: Remove do topo da Pilha)
                    if (pilhaDeLivros.isEmpty()) {
                        System.out.println("\nA Pilha está vazia!");
                    } else {
                        // pop() remove o livro que está no topo (o último que entrou)
                        String livroRetirado = pilhaDeLivros.pop(); 
                        System.out.println("\nUm Livro foi retirado da pilha! (" + livroRetirado + ")");
                        
                        System.out.println("\n--- Pilha após retirada ---");
                        if (pilhaDeLivros.isEmpty()) {
                            System.out.println("A Pilha agora está vazia.");
                        } else {
                            listarPilha(pilhaDeLivros);
                        }
                    }
                    break;

                case 0:
                    System.out.println("\nPrograma Finalizado!");
                    break;

                default:
                    System.out.println("\nOpção inválida! Tente novamente.");
            }
        } while (opcao != 0);

        scanner.close();
    }

    /**
     * Método auxiliar para listar e exibir os elementos da pilha.
     * @param pilha A Deque de Strings (livros) a ser listada.
     */
    private static void listarPilha(Deque<String> pilha) {
        // Usa um for-each para exibir os elementos da pilha.
        for (String livro : pilha) {
            System.out.println(" |-> " + livro);
        }
    }
}