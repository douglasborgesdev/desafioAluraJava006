package br.com.douglas.desafioAluraJava006.main;

import java.io.IOException;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		MensagemBoasVindas("Praticando Java: condicionais if e else");
		MenuDeOpcoes();
		
	}
	
	public static void MensagemBoasVindas(String titulo) {
		try {
			LimparTerminal();
		} catch (IOException | InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println(
			      "╭━━━╮╱╱╱╱╱╱╱╱╱╱╱╱╱╭╮╱╱╱╱╱╭╮╱╱╱╱╱╱╱╱╱╱╱╭╮╱╱╱╭━━━┳╮╱╱╱╱╱╱╱╱╭╮\n"
				+ "┃╭━╮┃╱╱╱╱╱╱╱╱╱╱╱╱╱┃┃╱╱╱╱╱┃┃╱╱╱╱╱╱╱╱╱╱╱┃┃╱╱╱┃╭━╮┃┃╱╱╱╱╱╱╱╱┃┃\n"
				+ "┃┃╱╰╋╮╭┳━┳━━┳━━╮╭━╯┣━━╮╱╱┃┣━━┳╮╭┳━━╮╭━╯┣━━╮┃┃╱┃┃┃╭╮╭┳━┳━━┫┃\n"
				+ "┃┃╱╭┫┃┃┃╭┫━━┫╭╮┃┃╭╮┃┃━┫╭╮┃┃╭╮┃╰╯┃╭╮┃┃╭╮┃╭╮┃┃╰━╯┃┃┃┃┃┃╭┫╭╮┣╯\n"
				+ "┃╰━╯┃╰╯┃┃┣━━┃╰╯┃┃╰╯┃┃━┫┃╰╯┃╭╮┣╮╭┫╭╮┃┃╰╯┃╭╮┃┃╭━╮┃╰┫╰╯┃┃┃╭╮┣╮\n"
				+ "╰━━━┻━━┻╯╰━━┻━━╯╰━━┻━━╯╰━━┻╯╰╯╰╯╰╯╰╯╰━━┻╯╰╯╰╯╱╰┻━┻━━┻╯╰╯╰┻╯");
		System.out.println("\n" + titulo);
		
	}
	
	
	public static void MenuDeOpcoes() {
			
		int exercicio = 0;

		do {
			System.out.println("\nSelecione um exercico abaixo:\n");

			System.out.println("1.  Verificando se um Numero é Par ou Impar");
			System.out.println("2.  Verificando Aprovação em uma Disciplina");
			System.out.println("3.  Validação de Senha");
			System.out.println("4.  Comparando Dois Numeros");
			System.out.println("5.  Verificação de Desconto em Compras");
			System.out.println("6.  Verificação de Dia Util");
			System.out.println("7.  Verificando se um Numero esta em um Intervalo");
			System.out.println("8.  Verificação de um Triangulo");
			System.out.println("9.  Verificação de Compatibilidade de Doação de Sangue");
			System.out.println("10. Verificação de Código de Acesso e Nível de Permissão");
			System.out.println("\n0.  Encerrar o Programa");
			System.out.print("\nOpção Desejada: ");
			Scanner leitura = new Scanner(System.in);
			exercicio = leitura.nextInt();

			switch (exercicio) {
			case 0:
				break;
			case 1:
				VerificandoSeNumeroParOuImpar();
				break;
			case 2:
				VerificandoAprovacaoEmUmaDiciplina();
				break;
			case 3:
				ValidacaoDeSenha();
				break;
			case 4:
				ComparandoDoisNumeros();
				break;
			case 5:
				VerificacaoDeDescontoEmCompras();
				break;
			case 6:
				VerificacaoDeDiUtil();
				break;
			case 7:
				VerificandoSeUmNumeroEstaEmUmIntervalo();
				break;
			case 8:
				VerificacaoDeUmTriangulo();
				break;
			case 9:
				VerificacaoDeCompatibilidadeDeDoacaoDeSangue();
				break;
			case 10:
				VerificacaoDeCodigoDeAcessoNivelDePermissao();
				break;
			default:
				System.out.println("Opção invalida tente novamente!");
				try {
					Thread.sleep(2000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		} while (exercicio < 0 || exercicio > 10);
	}
	
	public static void VoltarAoMenu() {
		
		Scanner leitura = new Scanner(System.in);
		System.out.print("\nDigite uma tecla para voltar ao menu...");
		leitura.nextLine();
		main(new String[] {});
	}
	
	public static void LimparTerminal() throws IOException, InterruptedException{
		new ProcessBuilder("clear").inheritIO().start().waitFor();
	}
	
	
	// Verificando se um Numero é Par ou Impar
	public static void VerificandoSeNumeroParOuImpar() {
		MensagemBoasVindas("EXERCICIO: Verificando se um Numero é Par ou Impar");
		
		
		System.out.print("\nDigite um numero inteiro: ");
		Scanner leitura = new Scanner(System.in);
		int valor = leitura.nextInt();
			
		System.out.println("\nO número " + valor + " é " + ( valor % 2 == 0 ? "par" : "ímpar" ) + ".");
		
		VoltarAoMenu();
		
	}

	// Verificando Aprovação em uma Disciplina
	public static void VerificandoAprovacaoEmUmaDiciplina() {
		
		MensagemBoasVindas("EXERCICIO: Verificando Aprovação em uma Disciplina");
		
		System.out.print("\nDigite a media das notas: ");
		
		Scanner leitura = new Scanner(System.in);
		double media = leitura.nextDouble();

		String SituacaoMedia = "";
		if (media >= 7.0) {
			SituacaoMedia = "aprovado";
		} else if (media >= 5.0) {
			SituacaoMedia = "em recuperação";
		} else {
			SituacaoMedia = "reprovado";
		}
		
		System.out.println("\nO aluno teve média " + media + " Situação: "+ SituacaoMedia +".");
		
		VoltarAoMenu();
		
	}

	// Validação de Senha
	public static void ValidacaoDeSenha() {
		
		MensagemBoasVindas("EXERCICIO: Validação de Senha");
		
		String senhaCorreta = "123456";
		
		System.out.print("\nDigite a senha: ");
		Scanner leitura = new Scanner(System.in);
		String senhaDigitada = leitura.next();

		System.out.println("\nAcesso " + ( senhaDigitada.equals(senhaCorreta) ? "permitido!" : "negado!" ) );
		
		VoltarAoMenu();
		
	}

	// Comparando Dois Numeros
	public static void ComparandoDoisNumeros() {
		
		MensagemBoasVindas("EXERCICIO: Comparando Dois Numeros");
		
		Scanner leitura = new Scanner(System.in);
		
		System.out.print("\nDigite o primeiro numero inteiro: ");
		int num1 = leitura.nextInt();
		System.out.print("\nDigite o segundo numero inteiro: ");
		int num2 = leitura.nextInt();

		if (num1 > num2) {
			System.out.println("\nO maior número é " + num1 + ".");
		} else if (num2 > num1) {
			System.out.println("\nO maior número é " + num2 + ".");
		} else {
			System.out.println("\nOs números são iguais.");
		}
		
		VoltarAoMenu();

	}

	// Verificação de Desconto em Compras
	public static void VerificacaoDeDescontoEmCompras() {
		
		MensagemBoasVindas("EXERCICIO: Verificação de Desconto em Compras");
		
		System.out.print("\nDigite o valor da compra: ");
		Scanner leitura = new Scanner(System.in);
		double valorCompra = leitura.nextDouble();

		if (valorCompra >= 100.0) {
			double desconto = valorCompra * 0.10;
			double valorComDesconto = valorCompra - desconto;
			System.out.printf("\nDesconto de 10%% aplicado.\nNovo valor: R$ %.2f\n", valorComDesconto);
		} else {
			System.out.printf("\nDesconto não aplicado.\nValor total: R$ %.2f\n", valorCompra);
		}
		
		VoltarAoMenu();
		
	}

	// Verificação de Dia Útil
	public static void VerificacaoDeDiUtil() {
		
		MensagemBoasVindas("EXERCICIO: Verificação de Dia Útil");
		
		System.out.print("\nDigite um dia da semana tudo minusculo: ");
		
		Scanner leitura = new Scanner(System.in);
		String dia = leitura.next();

		if (dia.equals("segunda") || dia.equals("terca") || dia.equals("quarta") || dia.equals("quinta")
				|| dia.equals("sexta")) {
			System.out.println("\n" + dia + " é um dia útil.");
		} else {
			System.out.println("\n" + dia + " não é um dia útil.");
		}
		
		VoltarAoMenu();
		
	}

	// Verificando se um Numero esta em um Intervalo
	public static void VerificandoSeUmNumeroEstaEmUmIntervalo() {
		
		MensagemBoasVindas("EXERCICIO: Verificando se um numero esta em um Intervalo");
		
		System.out.print("\nDigite um numero inteiro: ");
		Scanner leitura = new Scanner(System.in);
		int valor = leitura.nextInt();

		if (valor >= 1000 && valor <= 5000) {
			System.out.println("\nO valor " + valor + " está dentro do intervalo permitido para empréstimo.");
		} else {
			System.out.println("\nO valor " + valor + " não está dentro do intervalo permitido para empréstimo.");
		}
		
		VoltarAoMenu();
		
	}

	// Verificação de um Triângulo
	public static void VerificacaoDeUmTriangulo() {
		
		MensagemBoasVindas("EXERCICIO: Verificação de um Triângulo");
		
		Scanner leitura = new Scanner(System.in);
		
		System.out.print("Digite o tamanho do primeiro lado: ");
		double lado1 = leitura.nextDouble();
		
		System.out.print("Digite o tamanho do segundo lado: ");
		double lado2 = leitura.nextDouble();
		
		System.out.print("Digite o tamanho do terceiro lado: ");
		double lado3 = leitura.nextDouble();
		
		if (lado1 + lado2 > lado3 && lado1 + lado3 > lado2 && lado2 + lado3 > lado1) {
			System.out.println("Os lados podem formar um triângulo.");
		} else {
			System.out.println("Os lados não podem formar um triângulo.");
		}
		
		VoltarAoMenu();
		
	}

	// Verificação de Compatibilidade de Doação de Sangue
	public static void VerificacaoDeCompatibilidadeDeDoacaoDeSangue() {
		
		MensagemBoasVindas("EXERCICIO: Verificação de Compatibilidade de Doação de Sangue");
		
		Scanner leitura = new Scanner(System.in);
		
		System.out.print("\nDigite a idade: ");
		int idade = leitura.nextInt();
		
		System.out.print("\nDigite o peso: ");
		double peso = leitura.nextDouble();

		boolean idadeValida = idade >= 18 && idade <= 65;
		boolean pesoValido = peso > 50;

		if (idadeValida && pesoValido) {
			System.out.println("\nO doador é compatível para doação de sangue.");
		} else {
			System.out.println("\nO doador não é compatível. Motivo:");
			if (!idadeValida) {
				System.out.println("\n- Deve ter entre 18 e 65 anos.");
			}
			if (!pesoValido) {
				System.out.println("\n- Deve pesar mais de 50 kg.");
			}
		}
		
		VoltarAoMenu();
		
	}

	// Verificação de Código de Acesso e Nível de Permissão
	public static void VerificacaoDeCodigoDeAcessoNivelDePermissao() {
		
		MensagemBoasVindas("EXERCICIO: Verificação de Código de Acesso e Nível de Permissão");
		
		Scanner leitura = new Scanner(System.in);
		System.out.print("\nDigite código de acesso: ");
		int codigoDigitado = leitura.nextInt();
		
		int codigoCorreto = 2023;
		int nivelPermissaoMinimo = 1;
		int nivelPermissaoMaximo = 3;

		System.out.print("\nDigite o nivel de permissão: ");
		int nivelPermissao = leitura.nextInt();

		boolean codigoValido = codigoDigitado == codigoCorreto;
		boolean permissaoValida = nivelPermissao >= nivelPermissaoMinimo && nivelPermissao <= nivelPermissaoMaximo;

		if (codigoValido && permissaoValida) {
			System.out.println("Acesso permitido. Bem-vindo ao sistema!");
		} else {
			System.out.println("Acesso negado. Motivo(s):");
			if (!codigoValido) {
				System.out.println("- Código de acesso incorreto.");
			}
			if (!permissaoValida) {
				System.out.println("- Nível de permissão inválido.");
			}
		}
		
		VoltarAoMenu();
		
	}
}
