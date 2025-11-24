package fag.objetos;

public class Funcionarios {

	
	private String nome;
	private double salario;
	private String cargo;
	private Construcoes construcao;
	
	public Funcionarios() {
		
	}
	
	public Funcionarios(String nome, double salario, String cargo) {
		setNome(nome);
		setSalario(salario);
		setCargo(cargo);
	}
	
	public String getNome() {
		return nome;
	}


	public void setNome(String nome) {
		if(nome != null && !nome.isBlank()) {
			 this.nome = nome;
		 }
	}
	
	public double getSalario() {
		return salario;
	}


	public void setSalario(double salario) {
		if(salario > 0) {
			this.salario = salario;
		}
	}

	public String getCargo() {
		return cargo;
	}

	public void setCargo(String cargo) {
		if(cargo != null && !cargo.isBlank()) {
			this.cargo = cargo;
		}
	}

	public Construcoes getConstrucao() { return construcao; }
    public void setConstrucao(Construcoes construcao) { this.construcao = construcao; }
    
    public void mostrarResumo() {
        System.out.println("Nome: " + nome + 
                           " | Cargo: " + cargo +
                           " | Salário: " + salario +
                           " | Construção: " + (construcao != null ? construcao.getNome() : "Nenhuma"));
    }
	
	
	
	

}
