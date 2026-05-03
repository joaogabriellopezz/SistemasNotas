
public class Aluno {
	
	private String nome;
	private String matricula;
	private double nota1, nota2, nota3;
	
	
	
	public Aluno(String nome, String matricula) {
		
		this.nome = nome;
		this.matricula = matricula;
		this.nota1 = 0.0;
		this.nota2 = 0.0;
		this.nota3 = 0.0;
	
	}


	public Aluno() {
		this.nome = "Sem nome";
		this.matricula = "000";
		this.nota1 = 0.0;
		this.nota2 = 0.0;
		this.nota3 = 0.0;
	}
	
	public void lancarNotas(double n1, double n2, double n3) {
		
		this.nota1 = n1;
		this.nota2 = n2;
		this.nota3 = n3;
		
		
	}
	
	public double calcularMedia() {
		
		double media = 0;
		
		media = media + ((nota1 + nota2 + nota3) / 3);
		
		return media;
		
	}
	
	public String verificarSituacao() {
		
		
		if(calcularMedia() >= 6.0) {
			
			return "APROVADO";
						
		}else if(calcularMedia()  >= 4.0) {
			
			return "RECUPERAÇÃO";
			
		}else {
			
			return "REPROVADO";
		
		}
		
	}
	
	


	public void exibirBoletim() {
		System.out.println("======================");
		System.out.println("Nome: " + this.nome);
		System.out.println("Matrícula: " + this.matricula);
		System.out.println("1° nota: " + this.nota1 + "\n2° nota: " + this.nota2 + "\n3° nota: " + this.nota3);
		System.out.printf("Média: %.2f %n", + this.calcularMedia());
		System.out.println("Situação: " + this.verificarSituacao());
		System.out.println("======================\n\n");

		
	}
	
	public String getNome() {
		return nome;
	}


	public void setNome(String nome) {
		this.nome = nome;
	}

}
