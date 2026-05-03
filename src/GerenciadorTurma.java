
public class GerenciadorTurma {
	
	private String nomeTurma;
	private Aluno[] alunos;
	private int contador;
	
	
	public GerenciadorTurma(String nomeTurma) {
	
		this.nomeTurma = nomeTurma;
		this.alunos = new Aluno[4];
		this.contador = 0;
		
	}
	
	public void cadastrarAluno(Aluno a) {
		
		if(this.contador < this.alunos.length) {
			
			this.alunos [this.contador] = a;
			
			this.contador++;
			
			
		}else {
			
			System.out.println("Turma com capacidade máxima atingida.\n");

		}
		
	}
	
	public void emitirBoletins() {
		
		for(int x = 0; x < contador; x++) {
			this.alunos[x].exibirBoletim();
		}
		
	}
	
	public int contarAprovados() {
		int aprovados = 0;
		
		for(int x = 0; x < contador; x++) {
			if(this.alunos[x].calcularMedia() >= 6.0) {
				
				aprovados++;
			}
		}
		return aprovados;
		
	}
	
	public void exibirMaiorMedia() {
		
		double maiorM = 0;
		String nomeM = "";
		
		for(int x = 0; x < contador; x++) {
			
			if(this.alunos[x].calcularMedia() > maiorM) {
				
				maiorM = this.alunos[x].calcularMedia();
				
				 nomeM = this.alunos[x].getNome();
	
			}	
		}
		System.out.println("=================");
		System.out.println("Nome: " + nomeM);
		System.out.printf("Média: %.2f %n",  maiorM);
		System.out.println("=================");
		System.out.println("\n");
	}

	
	public Aluno[] getAlunos() {
		return alunos;
	}

	public void setAlunos(Aluno[] alunos) {
		this.alunos = alunos;
	}
	
	

}
