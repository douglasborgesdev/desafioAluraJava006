package br.com.douglas.desafioAluraJava006.main;

public class Main {

	public static void main(String[] args) {

		System.out.println("-------------------------------------------\n");

		System.out.println("Verificando se um Numero é Par ou Impar");
		VerificandoSeNumeroParOuImpar();

		System.out.println("-------------------------------------------\n");

		System.out.println("Verificando Aprovação em uma Disciplina");
		VerificandoAprovacaoEmUmaDiciplina();

		System.out.println("-------------------------------------------\n");

		System.out.println("Validação de Senha");
		ValidacaoDeSenha();

		System.out.println("-------------------------------------------\n");

		System.out.println("Comparando Dois Numeros");
		ComparandoDoisNumeros();

		System.out.println("-------------------------------------------\n");

		System.out.println("Verificação de Desconto em Compras");
		VerificacaoDeDescontoEmCompras();

		System.out.println("-------------------------------------------\n");

		System.out.println("Verificação de Dia Util");
		VerificacaoDeDiUtil();

		System.out.println("-------------------------------------------\n");

		System.out.println("Verificando se um Numero esta em um Intervalo");
		VerificandoSeUmNumeroEstaEmUmIntervalo();

		System.out.println("-------------------------------------------\n");

		System.out.println("Verificação de um Triangulo");
		VerificacaoDeUmTriangulo();

		System.out.println("-------------------------------------------\n");

		System.out.println("Verificação de Compatibilidade de Doação de Sangue");
		VerificacaoDeCompatibilidadeDeDoacaoDeSangue();
		
		System.out.println("-------------------------------------------\n");

		System.out.println("Verificação de Código de Acesso e Nível de Permissão");
		VerificacaoDeCodigoDeAcessoNivelDePermissao();
		
	}

	// Verificando se um Numero é Par ou Impar
	public static void VerificandoSeNumeroParOuImpar() {
		int valor = 7;
		if (valor % 2 == 0) {
			System.out.println("O número " + valor + " é par.");
		} else {
			System.out.println("O número " + valor + " é ímpar.");
		}
	}

	// Verificando Aprovação em uma Disciplina
	public static void VerificandoAprovacaoEmUmaDiciplina() {
		double media = 4.3;

		if (media >= 7.0) {
			System.out.println("O aluno teve média " + media + " e foi aprovado.");
		} else if (media >= 5.0) {
			System.out.println("O aluno teve média " + media + " e está de recuperação.");
		} else {
			System.out.println("O aluno teve média " + media + " e foi reprovado.");
		}
	}

	// Validação de Senha
	public static void ValidacaoDeSenha() {
		String senhaCorreta = "123456";
		String senhaDigitada = "12345";

		if (senhaDigitada.equals(senhaCorreta)) {
			System.out.println("Acesso permitido!");
		} else {
			System.out.println("Acesso negado!");
		}
	}

	// Comparando Dois Numeros
	public static void ComparandoDoisNumeros() {
		int num1 = 10;
		int num2 = 11;

		if (num1 > num2) {
			System.out.println("O maior número é " + num1 + ".");
		} else if (num2 > num1) {
			System.out.println("O maior número é " + num2 + ".");
		} else {
			System.out.println("Os números são iguais.");
		}

	}

	// Verificação de Desconto em Compras
	public static void VerificacaoDeDescontoEmCompras() {
		double valorCompra = 350;

		if (valorCompra >= 100.0) {
			double desconto = valorCompra * 0.10;
			double valorComDesconto = valorCompra - desconto;
			System.out.printf("Desconto de 10%% aplicado.\nNovo valor: R$ %.2f\n", valorComDesconto);
		} else {
			System.out.printf("Desconto não aplicado.\nValor total: R$ %.2f\n", valorCompra);
		}
	}

	// Verificação de Dia Util
	public static void VerificacaoDeDiUtil() {
		String dia = "domingo";

		if (dia.equals("segunda") || dia.equals("terca") || dia.equals("quarta") || dia.equals("quinta")
				|| dia.equals("sexta")) {
			System.out.println(dia + " é um dia útil.");
		} else {
			System.out.println(dia + " não é um dia útil.");
		}
	}

	// Verificando se um Numero esta em um Intervalo
	public static void VerificandoSeUmNumeroEstaEmUmIntervalo() {
		int valor = 1500;

		if (valor >= 1000 && valor <= 5000) {
			System.out.println("O valor " + valor + " está dentro do intervalo permitido para empréstimo.");
		} else {
			System.out.println("O valor " + valor + " não está dentro do intervalo permitido para empréstimo.");
		}
	}

	// Verificação de um Triangulo
	public static void VerificacaoDeUmTriangulo() {
		int lado1 = 3;
		int lado2 = 4;
		int lado3 = 5;
		if (lado1 + lado2 > lado3 && lado1 + lado3 > lado2 && lado2 + lado3 > lado1) {
			System.out.println("Os lados podem formar um triângulo.");
		} else {
			System.out.println("Os lados não podem formar um triângulo.");
		}
	}

	// Verificação de Compatibilidade de Doação de Sangue
	public static void VerificacaoDeCompatibilidadeDeDoacaoDeSangue() {
		int idade = 32;
		double peso = 109;

		boolean idadeValida = idade >= 18 && idade <= 65;
		boolean pesoValido = peso > 50;

		if (idadeValida && pesoValido) {
			System.out.println("O doador é compatível para doação de sangue.");
		} else {
			System.out.println("O doador não é compatível. Motivo:");
			if (!idadeValida) {
				System.out.println("- Deve ter entre 18 e 65 anos.");
			}
			if (!pesoValido) {
				System.out.println("- Deve pesar mais de 50 kg.");
			}
		}
	}

	// Verificação de Código de Acesso e Nível de Permissão
	public static void VerificacaoDeCodigoDeAcessoNivelDePermissao() {
		int codigoCorreto = 2023;
		int nivelPermissaoMinimo = 1;
		int nivelPermissaoMaximo = 3;
		
		int codigoDigitado = 2023;

		int nivelPermissao = 2;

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
	}
}
