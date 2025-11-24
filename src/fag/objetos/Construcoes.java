package fag.objetos;

import java.util.ArrayList;
import java.util.List;

public class Construcoes {

	
	private String nome;
	private String endereco;
	private String data;
	private List<Funcionarios> funcionarios = new ArrayList();
	
	public Construcoes() {
		
	}
	
	public Construcoes(String nome, String endereco, String data) {
		setNome(nome);
		setEndereco(endereco);
		setData(data);
	}

	public void addFuncionario(Funcionarios func) {
	        funcionarios.add(func);
	    }

	 public void removerFuncionario(Funcionarios func) {
	        funcionarios.remove(func);
	    }
	 
	 public void listarFuncionarios() {
	        if (funcionarios.isEmpty()) {
	            System.out.println("Nenhum funcionário alocado.");
	            return;
	        }

	        int i = 1;
	        for (Funcionarios func : funcionarios) {
	            System.out.println(i++ + ") " + func.getNome() + " - " + func.getCargo());
	        }
	    }
	    
	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		if(nome != null && !nome.isBlank()) {
			this.nome = nome;
		}
	}

	public String getEndereco() {
			return endereco;
			
		}

	public void setEndereco(String endereco) {
		if(endereco != null && !endereco.isBlank()) {
			this.endereco = endereco;
		}
	}

	public String getData() {
		return data;
	}

	public void setData(String data) {
		if(data != null && !data.isBlank()) {
			this.data = data;
		}
	}
	
	public void mostrarResumo() {
		System.out.printf("Contrução: %s, Endereço: %s, data: %s\n", nome, endereco, data);
		
	}

}
