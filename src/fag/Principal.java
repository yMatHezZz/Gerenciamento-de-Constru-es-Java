package fag;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import fag.objetos.Construcoes;
import fag.objetos.Funcionarios;


public class Principal {

	public static Scanner scan = new Scanner(System.in);
	static List<Funcionarios> funcionarios = new ArrayList<>();
	static List<Construcoes> construcoes = new ArrayList<>();
	
	
	
	public static void main(String[] args) {
	mostrarMenuInicial();

	}

	private static void mostrarMenuInicial() {
		int opcao = 0;
		System.out.println("------------------- Bem Vindo -------------------");
		do {
			System.out.println("----------------Menu Inicial--------------");
			System.out.println("1 - Acessar Menu das construções!");
			System.out.println("2 - Acessar Menu dos Funcionarios!");
			System.out.println("0 - Sair");
            System.out.print("Escolha: ");
			opcao = scan.nextInt();
			scan.nextLine();
			validarEscolhaInicial(opcao);
		} while(opcao != 0 );
		
	}
	
	
	
	private static void validarEscolhaInicial(int opcao) {
		switch(opcao) {
		case 1:
			mostrarMenuConstrucoes();
			break;
		case 2:
			mostrarMenuFuncionarios();
			break;
		case 0:
			System.out.println("Muito obrigado por utilizar o sistema!");
			break;
		default:
			System.out.println("Selecione uma opção válida!");
			break;
		}
	}

	private static void mostrarMenuConstrucoes() {
		int escolhaConstrucao = 0;
		
		do {
			System.out.println("\n------------------- Menu de Construções -------------------");
			System.out.println("1 - Consultar Construções!");
			System.out.println("2 - Cadastrar nova Construção!");
			System.out.println("3 - Remover Construção!");
			System.out.println("4 - Editar Construção!");
			System.out.println("0 - Sair!");
			escolhaConstrucao = scan.nextInt();
			scan.nextLine();
			validarEscolhaConstrucao(escolhaConstrucao);
		} while (escolhaConstrucao != 0);
	}
		
	private static void validarEscolhaConstrucao(int escolhaConstrucao) {
		switch(escolhaConstrucao) {
		case 1:
			consultarConstrucao();
			break;
		case 2:
			cadastrarConstrucao();
			break;
		case 3:
			removerConstrucao();
			break;
		case 4:
			editarConstrucao();
			break;
		case 0:
			System.out.println("Muito obrigado por utilizar o sistema!");
			break;
		default:
			System.out.println("Selecione uma opção válida!");
			break;
		}
	}

	private static void editarConstrucao() {
		consultarConstrucao();
		if(construcoes.isEmpty()) return;
		
		System.out.print("Informe o número da construção a ser editada: ");
        int indice = scan.nextInt();
        scan.nextLine();
        
        if (indice <= 0 || indice > construcoes.size()) {
            System.out.println("Número inválido. Operação cancelada.");
            return;
        }
        
        Construcoes con = construcoes.get(indice - 1);
		
        System.out.print("Novo nome (" + con.getNome() + "): ");
        String novoNome = scan.nextLine();
        if (!novoNome.isBlank()) con.setNome(novoNome);
        
        System.out.println("Novo Endereço (" + con.getEndereco() + "): ");
        String novoEndereco = scan.nextLine();
        if(!novoEndereco.isBlank()) con.setEndereco(novoEndereco);
        
        System.out.println("Nova data (" + con.getData()+ "): ");
        String novaData = scan.nextLine();
        if(!novaData.isBlank()) con.setData(novaData);
        
        System.out.println("Construção Atualizada com Sucesso. ");
		
	}

	private static void removerConstrucao() {
		consultarConstrucao();
		if(construcoes.isEmpty()) return;
		
		System.out.print("Informe o número da Construção a ser removida: ");
        int indice = scan.nextInt();
        scan.nextLine();
		
        if (indice > 0 && indice <= construcoes.size()) {
        	construcoes.remove(indice - 1);
            System.out.println("Construção removida com sucesso.");
        } else {
            System.out.println("Índice inválido. Nenhuma Construção removida.");
        }
		
	}

	private static void cadastrarConstrucao() {
		System.out.println("Digite o nome da Construção, ex: JF Mobilias ");
		String nome = scan.nextLine();
		
		 if (nome.isBlank()) {
	            System.out.println("Nome inválido. Operação cancelada.");
	            return;
	        }
		 
		 System.out.println("Entre com o Endereço: ");
		 String endereco = scan.nextLine();
		 if(endereco.isBlank()) {
			 System.out.println("Data Inválida.");
		 }
		 
		 
		 System.out.println("Entre com a Data, ex: 22 de Outubro. " );
		 String data = scan.nextLine();
		 
		 if(data.isBlank()) {
			 System.out.println("Data Inválida.");
		 }
		 
		 construcoes.add(new Construcoes(nome, endereco, data));
		 System.out.println("Construção Cadastrada.");
		
	}

	private static void consultarConstrucao() {
		System.out.println("\n----------- LISTA DE CONTRUÇÕES -----------");
        if (construcoes.isEmpty()) {
            System.out.println("Nenhuma Construção cadastrada no momento.");
        } else {
            int indice = 1;
            for (Construcoes con : construcoes) {
                System.out.printf("%d) ", indice++);
                con.mostrarResumo();
            }
        }
		
	}


	private static void mostrarMenuFuncionarios() {
		int escolha = 0;
		
		do {
			System.out.println("\n------------------- Menu Funcionários -------------------");
			System.out.println("1 - Consultar Funcionarios!");
			System.out.println("2 - Cadastrar Funcionario!");
			System.out.println("3 - Remover Funcionario!");
			System.out.println("4 - Editar Funcionario!");
			System.out.println("5 - Vincular funcionário a uma construção!");
			System.out.println("0 - Sair!");
			escolha = scan.nextInt();
			scan.nextLine();
			validarEscolha(escolha);
		} while (escolha != 0);
	}

	public static void validarEscolha(int escolha){
		switch(escolha) {
		case 1:
			consultarFuncionarios();
			break;
		case 2:
			cadastrarFuncionario();
			break;
		case 3:
			removerFuncionario();
			break;
		case 4:
			editarFuncionario();
			break;
		case 5:
			 vincularFuncionarioConstrucao();
			break;
		case 0:
			System.out.println("Muito obrigado por utilizar o sistema!");
			break;
		default:
			System.out.println("Selecione uma opção válida!");
			break;
		}
	}

	private static void vincularFuncionarioConstrucao() {
		 consultarFuncionarios();
		    if (funcionarios.isEmpty()) return;

		    System.out.print("Escolha o número do funcionário: ");
		    int indFunc = scan.nextInt();
		    scan.nextLine();

		    if (indFunc < 1 || indFunc > funcionarios.size()) {
		        System.out.println("Funcionário inválido!");
		        return;
		    }

		    Funcionarios func = funcionarios.get(indFunc - 1);

		    consultarConstrucao();
		    if (construcoes.isEmpty()) return;

		    System.out.print("Escolha o número da construção: ");
		    int indCons = scan.nextInt();
		    scan.nextLine();

		    if (indCons < 1 || indCons > construcoes.size()) {
		        System.out.println("Construção inválida!");
		        return;
		    }

		    Construcoes con = construcoes.get(indCons - 1);

		    // remover da construção antiga
		    if (func.getConstrucao() != null) {
		        func.getConstrucao().removerFuncionario(func);
		    }

		    // vincular novo
		    func.setConstrucao(con);
		    con.addFuncionario(func);

		    System.out.println("Funcionário vinculado com sucesso!");
		}
		


	private static void editarFuncionario() {
		consultarFuncionarios();
		if(funcionarios.isEmpty()) return;
		
		System.out.print("Informe o número do funcionario a ser editado: ");
        int indice = scan.nextInt();
        scan.nextLine();
        
        if (indice <= 0 || indice > funcionarios.size()) {
            System.out.println("Número inválido. Operação cancelada.");
            return;
        }
        
        Funcionarios func = funcionarios.get(indice - 1);
		
        System.out.print("Novo nome (" + func.getNome() + "): ");
        String novoNome = scan.nextLine();
        if (!novoNome.isBlank()) func.setNome(novoNome);
        
        System.out.println("Novo salário (" + func.getSalario() + "): ");
        double novoSalario = scan.nextDouble();
        scan.nextLine();
        func.setSalario(novoSalario);
        
        System.out.println("Novo cargo (" + func.getCargo()+ "): ");
        String novoCargo = scan.nextLine();
        if(!novoCargo.isBlank()) func.setCargo(novoCargo);
        
        System.out.println("Funcionario Atualizado com Sucesso. ");
	}

	private static void cadastrarFuncionario() {
		System.out.println("Digite o nome do Funcionario: ");
		String nome = scan.nextLine();
		
		 if (nome.isBlank()) {
	            System.out.println("Nome inválido. Operação cancelada.");
	            return;
	        }
		 
		 System.out.println("Entre com o Salário: ");
		 double salario = scan.nextDouble();
		 scan.nextLine();
		 
		 System.out.println("Entre com o cargo: " );
		 String cargo = scan.nextLine();
		 
		 if(cargo.isBlank()) {
			 System.out.println("Cargo Inválido.");
		 }
		 
		 funcionarios.add(new Funcionarios(nome, salario, cargo));
		 System.out.println("Funcionario Cadastrado.");
	}

	private static void removerFuncionario() {
		consultarFuncionarios();
		if(funcionarios.isEmpty()) return;
		
		System.out.print("Informe o número do funcionario a ser removido: ");
        int indice = scan.nextInt();
        scan.nextLine();
		
        if (indice > 0 && indice <= funcionarios.size()) {
            funcionarios.remove(indice - 1);
            System.out.println("Funcionario removido com sucesso.");
        } else {
            System.out.println("Índice inválido. Nenhum Funcionario removido.");
        }
	}

	private static void consultarFuncionarios() {
		System.out.println("\n----------- LISTA DE FUNCIONARIOS -----------");
        if (funcionarios.isEmpty()) {
            System.out.println("Nenhum funcionario cadastrado no momento.");
        } else {
            int indice = 1;
            for (Funcionarios func : funcionarios) {
                System.out.printf("%d) ", indice++);
                func.mostrarResumo();
            }
        }
		
	}

}
