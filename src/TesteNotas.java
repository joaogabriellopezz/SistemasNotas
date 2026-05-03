
import java.util.Scanner;

public class TesteNotas {

	public static void main(String[] args) {
		
		int escolha = 1;
		
		Scanner leia = new Scanner(System.in);
		
		GerenciadorTurma g1 = new GerenciadorTurma("3° Ano A");
		
		Aluno a1 = new Aluno("João", "060124");
		Aluno a2 = new Aluno("Coly", "030406");
		Aluno a3 = new Aluno();
		
		a3.lancarNotas(10.0, 5.0, 7.0);

		g1.cadastrarAluno(a1);
		g1.cadastrarAluno(a2);
		g1.cadastrarAluno(a3);
		
		do {
			
			System.out.println("=====  SISTEMA DE NOTAS - 3° Ano A  =====");
			
			System.out.println("1 - Emitir boletins de todos os alunos");
			System.out.println("2 - Exibir quantidade de alunos aprovados");
			System.out.println("3 - Exibir aluno com maior média");
			System.out.println("4 - Lançar notas para um aluno pelo índice");
			System.out.println("0 - Sair do sistema\n");
			System.out.print("Escolha uma opção: ");
			
			escolha = leia.nextInt();
			
			System.out.println("\n");
			
			switch (escolha) {
			
			
			case 1:
					
			g1.emitirBoletins();
				break;
				
				
			case 2:
				System.out.println("========================================");
				System.out.println("Quantidade total de alunos aprovados: " + g1.contarAprovados());
				System.out.println("========================================\n\n");
				break;
				
				
			case 3: 
				
				g1.exibirMaiorMedia();
				break;
				
				
			case 4: 
				
				int i = 0;
				System.out.println("========================================");
				System.out.print("Digite o índice do aluno (0, 1 ou 2): ");
				i = leia.nextInt();
				System.out.println("========================================\n");
				
				
				 if (i >= 0 && i < 3) {
				 System.out.println("==========");
				 System.out.print("Nota 1: ");
		         double n1 = leia.nextDouble();
		         System.out.println("==========");
		         
		         System.out.print("\n==========");       
		         System.out.print("\nNota 2: ");
		         double n2 = leia.nextDouble();
		         System.out.println("==========");

		         System.out.print("\n==========");
		         System.out.print("\nNota 3: ");
		         double n3 = leia.nextDouble();	 
		         System.out.println("==========\n");

		         g1.getAlunos()[i].lancarNotas(n1, n2, n3);
		         g1.getAlunos()[i].exibirBoletim();
		          
				 }else {
			         System.out.println("====================");
					 System.out.println("Índice inválido...");
			         System.out.println("====================\n");

				 }
				 break;
				 
				 
			case 0:
				System.out.println("===================");
				System.out.println("Sistema encerrado.");
				System.out.println("===================");
				break;
				
			default:
				System.out.println("================================");
				System.out.println("Opção inválida. Tente novamente.");
				System.out.println("================================\n");

				break;
			}
			
				           
			
			
			
		}while(escolha != 0);
		
		}
	}


	
