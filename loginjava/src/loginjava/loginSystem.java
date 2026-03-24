package loginjava;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class loginSystem {

    private static Map<String, String> bancoDeDados = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao = -1;

        while (opcao != 0) {
            exibirMenu();
            try {
                opcao = Integer.parseInt(sc.nextLine());
                processarEscolha(opcao);
            } catch (NumberFormatException e) {
                System.out.println("Digite apenas números inteiros.");
            }
        }
    }

    private static void exibirMenu() {
        System.out.println("\n SISTEMA LOG");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Login");
        System.out.println("3 - Redefinir Senha");
        System.out.println("0 - Sair");
        System.out.print("Escolha: ");
    }

    private static void processarEscolha(int opcao) {
        switch (opcao) {
            case 1 -> cadastrarUsuario();
            case 2 -> realizarLogin();
            case 3 -> alterarSenha();
            case 0 -> System.out.println("Encerrando");
            default -> System.out.println("Opção inválida!");
        }
    }

    private static void cadastrarUsuario() {
        String email = lerValidarEmail();
        String senha = lerValidarSenha("Crie uma senha (mín. 4 caracteres): ");
        
        bancoDeDados.put(email, senha);
        System.out.println("Usuário registrado.");
    }

    private static void realizarLogin() {
        System.out.print("E-mail: ");
        String email = sc.nextLine();
        System.out.print("Senha: ");
        String senha = sc.nextLine();

        if (bancoDeDados.containsKey(email) && bancoDeDados.get(email).equals(senha)) {
            System.out.println("\n Acesso liberado!");
        } else {
            System.out.println("\n Credenciais inválidas.");
        }
    }

    private static void alterarSenha() {
        System.out.print("Informe o e-mail: ");
        String email = sc.nextLine();

        if (bancoDeDados.containsKey(email)) {
            String novaSenha = lerValidarSenha("Nova senha (mín. 4 caracteres): ");
            bancoDeDados.put(email, novaSenha);
            System.out.println("Senha atualizada.");
        } else {
            System.out.println("E-mail não encontrado.");
        }
    }

    private static String lerValidarEmail() {
        while (true) {
            System.out.print("Digite o e-mail: ");
            String email = sc.nextLine();
            if (email.contains("@")) return email;
            System.out.println("E-mail precisa conter '@'.");
        }
    }

    private static String lerValidarSenha(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String senha = sc.nextLine();
            if (senha.length() >= 4) return senha;
            System.out.println("Senha muito curta.");
        }
    }
}