import java.security.SecureRandom;
import java.util.Scanner;

public class Main {
    private static final String caracteres = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890-=+_)(*&%$#@!{}[]<>,.";

    public static String gerarSenha(int comprimento) {
        SecureRandom geradorDeNumeroAleatorio = new SecureRandom();
        StringBuilder senha = new StringBuilder(comprimento);

        for (int i = 0; i < comprimento; i++) {
            int indice = geradorDeNumeroAleatorio.nextInt(caracteres.length());
            senha.append(caracteres.charAt(indice));
        }

        return senha.toString();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o comprimento da senha que deseja: ");
        int comprimentoSenha = sc.nextInt();

        String senha = gerarSenha(comprimentoSenha);

        System.out.println("Senha gerada: " + senha);
    }
}