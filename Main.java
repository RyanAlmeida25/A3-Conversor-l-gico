import java.util.Scanner;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

public class Main {

    private static SecretKey chave;

    static {
        try {
            KeyGenerator kg = KeyGenerator.getInstance("AES");
            kg.init(128); 
            chave = kg.generateKey();
        } catch (Exception e) {
            System.out.println("Erro ao gerar chave AES");
        }
    }

    public static String gerarHash(String txt) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hashBytes = md.digest(txt.getBytes());
        StringBuilder sb = new StringBuilder();

        for (byte b : hashBytes) {
            sb.append(String.format("%02x", b));
        }

        return sb.toString();
    }

    public static String criptografar(String txt) throws Exception {
        Cipher c = Cipher.getInstance("AES");
        c.init(Cipher.ENCRYPT_MODE, chave);
        byte[] saida = c.doFinal(txt.getBytes());
        return Base64.getEncoder().encodeToString(saida);
    }

    public static void mostrarLogica(int a, int b) {
        int and = (a == 1 && b == 1) ? 1 : 0;
        int or = (a == 1 || b == 1) ? 1 : 0;
        int notA = (a == 1 ? 0 : 1);
        int notB = (b == 1 ? 0 : 1);

        System.out.println("a b | AND OR | NOT(a) NOT(b)");
        System.out.println(a + " " + b + " |  " + and + "   " + or + "  |    " + notA + "      " + notB);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 4) {

            System.out.println("  MENU  ");
            System.out.println("1 - Conversões");
            System.out.println("2 - Lógica (AND / OR / NOT)");
            System.out.println("3 - Segurança (hash e criptografia)");
            System.out.println("4 - Sair");
            System.out.print("Opção: ");

            try {
                opcao = Integer.parseInt(input.nextLine());
            } catch (Exception e) {
                opcao = 0;
            }

            if (opcao == 1) {

                System.out.println(" Conversões ");
                while (true) {
                    System.out.println("\n1 - Decimal para binario");
                    System.out.println("2 - Binario para decimal");
                    System.out.println("3 - Decimal para hexadecimal");
                    System.out.println("4 - Hexadecimal para decimal");
                    System.out.println("5 - Binario para hexadecimal");
                    System.out.println("6 - Hexadecimal para binario");
                    System.out.println("Qualquer Tecla - Voltar");

                    String inputSel = input.nextLine();

                    if (inputSel.equals("1")) {
                        System.out.print("Digite o numero decimal: ");
                        try {
                            int decimal = Integer.parseInt(input.nextLine());
                            String binario = Integer.toBinaryString(decimal);
                            System.out.println("O numero em binario é: " + binario);
                        } catch (Exception e) { System.out.println("Valor inválido"); }

                    } else if (inputSel.equals("2")) {
                        System.out.print("Digite o numero binario: ");
                        String binario = input.nextLine();
                        try {
                            int decimal = Integer.parseInt(binario, 2);
                            System.out.println("O numero em decimal é: " + decimal);
                        } catch (Exception e) { System.out.println("Binario inválido"); }

                    } else if (inputSel.equals("3")) {
                        System.out.print("Digite o numero decimal: ");
                        try {
                            int decimal = Integer.parseInt(input.nextLine());
                            String hexadecimal = Integer.toHexString(decimal);
                            System.out.println("O numero em hexadecimal é: " + hexadecimal);
                        } catch (Exception e) { System.out.println("Valor inválido"); }

                    } else if (inputSel.equals("4")) {
                        System.out.print("Digite o numero hexadecimal: ");
                        String hexadecimal = input.nextLine();
                        try {
                            int decimal = Integer.parseInt(hexadecimal, 16);
                            System.out.println("O numero em decimal é: " + decimal);
                        } catch (Exception e) { System.out.println("Hex inválido"); }

                    } else if (inputSel.equals("5")) {
                        System.out.print("Digite o numero binario: ");
                        String binario = input.nextLine();
                        try {
                            int decimal = Integer.parseInt(binario, 2);
                            String hexadecimal = Integer.toHexString(decimal);
                            System.out.println("O numero em hexadecimal é: " + hexadecimal);
                        } catch (Exception e) { System.out.println("Binario inválido"); }

                    } else if (inputSel.equals("6")) {
                        System.out.print("Digite o numero hexadecimal: ");
                        String hexadecimal = input.nextLine();
                        try {
                            int decimal = Integer.parseInt(hexadecimal, 16);
                            String binario = Integer.toBinaryString(decimal);
                            System.out.println("O numero em binario é: " + binario);
                        } catch (Exception e) { System.out.println("Hex inválido"); }

                    } else {
                        System.out.println("Voltando ao menu principal...");
                        break;
                    }
                }

            } else if (opcao == 2) {

                System.out.println(" Lógica Booleana ");
                try {
                    System.out.print("Valor de a (0 ou 1): ");
                    int a = Integer.parseInt(input.nextLine());
                    System.out.print("Valor de b (0 ou 1): ");
                    int b = Integer.parseInt(input.nextLine());

                    if ((a == 0 || a == 1) && (b == 0 || b == 1)) {
                        mostrarLogica(a, b);
                    } else {
                        System.out.println("Só pode 0 ou 1");
                    }

                } catch (Exception e) {
                    System.out.println("Erro na entrada");
                }

            } else if (opcao == 3) {

                System.out.println(" Segurança ");
                System.out.print("Digite um texto: ");
                String txt = input.nextLine();

                try {
                    String h = gerarHash(txt);
                    String c = criptografar(txt);

                    System.out.println("Hash SHA-256: " + h);
                    System.out.println("Criptografado (AES): " + c);

                } catch (Exception e) {
                    System.out.println("Erro na parte de segurança");
                }

            } else if (opcao == 4) {
                System.out.println("Saindo...");
            } else {
                System.out.println("Opção inválida!");
            }

            System.out.println();
        }

        input.close();
    }
}