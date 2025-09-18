package atividade06;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Exercicio1 {

		public static void main(String[] args) {
		        
			// Inicialização do Scanner para ler a entrada do teclado
	        Scanner scanner = new Scanner(System.in);
	        // Inicialização da Fila, usando LinkedList para o comportamento FIFO
	        Queue<String> fila = new LinkedList<>();

	        int opcao;

	        do {
	            System.out.println("\n==================================");
	            System.out.println("      MENU FILA DE ATENDIMENTO      ");
	            System.out.println("====================================");
	            System.out.println("1 - Adicionar Cliente na Fila");
	            System.out.println("2 - Listar Clientes na Fila");
	            System.out.println("3 - Chamar Cliente (Atender/Remover)");
	            System.out.println("0 - Sair");
	            System.out.println("------------------------------------");
	            System.out.print("Digite uma opção: ");

	            // Tratamento de exceção para evitar que o programa quebre
	            try {
	                opcao = scanner.nextInt();
	                scanner.nextLine(); // Limpar o buffer
	            } catch (java.util.InputMismatchException e) {
	                System.out.println("\nERRO: Opção inválida! Digite apenas números inteiros.");
	                scanner.nextLine(); // Limpar o buffer em caso de erro
	                opcao = -1; 
	                continue; 
	            }

	            switch (opcao) {
	                case 1:
	                    // Adicionar Cliente (add() - Insere no final/cauda)
	                    System.out.print("Digite o nome do Cliente: ");
	                    String nome = scanner.nextLine();
	                    fila.add(nome);
	                    System.out.println("\nCliente **" + nome + "** Adicionado!");
	                    System.out.println("Fila atualizada:");
	                    listarFila(fila);
	                    break;

	                case 2:
	                    // Listar Clientes (Verifica se a fila está vazia)
	                    if (fila.isEmpty()) {
	                        System.out.println("\nA Fila está vazia!");
	                    } else {
	                        System.out.println("\n--- Lista de Clientes na Fila ---");
	                        listarFila(fila);
	                    }
	                    break;

	                case 3:
	                    // Chamar Cliente (poll() - Remove e retorna o primeiro/cabeça - FIFO)
	                    if (fila.isEmpty()) {
	                        System.out.println("\nA Fila está vazia! Não há clientes para chamar.");
	                    } else {
	                        String clienteAtendido = fila.poll(); 
	                        System.out.println("\nO Cliente **" + clienteAtendido + "** foi Chamado e Atendido!");
	                        
	                        System.out.println("Fila após atendimento:");
	                        if (fila.isEmpty()) {
	                            System.out.println("A Fila agora está vazia.");
	                        } else {
	                            listarFila(fila);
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

	        // Fechar o Scanner ao sair
	        scanner.close();
	    }

	    /**
	     * Método auxiliar para listar os elementos da fila.
	     * @param fila A fila de Strings a ser listada.
	     */
	    private static void listarFila(Queue<String> fila) {
	        if (fila.isEmpty()) {
	             System.out.println("[Fila vazia]");
	             return;
	        }
	        int posicao = 1;
	        for (String cliente : fila) {
	            System.out.println(" | " + posicao + "º -> " + cliente);
	            posicao++;
	        }
	    }
	}