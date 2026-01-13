import java.io.*;
import java.nio.file.*;
import java.util.Scanner;

public class EncryptionTool {

    //Ceaser Cipher encryption
    public static String caesarEncrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {


                char base = Character.isUpperCase(c) ? 'A' : 'a';
                //Shift character and wrap around using modulo
                c = (char) ((c - base + shift) % 26 + base);
            }
            result.append(c);
        }
        return result.toString();
    }

    public static String caesarDecrypt(String text, int shift) {
        return caesarEncrypt(text, 26 - shift);

    }

    public static String xorCipher(String text, String key) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            //XOR each character with corresponding key character (cycling through key )
            char encrypted = (char) (text.charAt(i) ^ key.charAt(i % key.length()));
            result.append(encrypted);
        }
        return result.toString();

    }

    //Read text from file
    public static String readFile(String filename) throws IOException {
        return new String(Files.readAllBytes(Paths.get(filename)));
    }

    //Write text to file
    public static void writeFile(String filename, String content) throws IOException {
        Files.write(Paths.get(filename), content.getBytes());
    }

    //Display menu and get choice
    public static void displayMenu() {
        System.out.println("1. Caesar cipher - Encrypt");
        System.out.println("2. Caesar Cipher - Decrypt");
        System.out.println("3. XOR Cipher - Encrypt");
        System.out.println("4. XOR Cipher - Decrypt");
        System.out.println("5. Encrypt File (Caesar)");
        System.out.println("6. Decrypt File (Caesar)");
        System.out.println("7. Encrypt file (XOR)");
        System.out.println("8. Decrypt file (XOR)");
        System.out.println("9. Exit");
        System.out.println("Choose an option");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();// Consume newline

            try {
                switch (choice) {
                    case 1:// Caesar Encrypt
                        System.out.println("Enter text to encrypt:");
                        String text1 = scanner.nextLine();
                        System.out.println("Enter shift value (1-25):");
                        int shift1 = scanner.nextInt();
                        scanner.nextLine();
                        String encrypted1 = caesarEncrypt(text1, shift1);

                        System.out.println("Encrypted:" + encrypted1);
                        break;

                    case 2://Caesar Decrypt
                        System.out.println("Enter text to decrypt:");
                        String text2 = scanner.nextLine();
                        System.out.println("Enter shift value (1-25):");
                        int shift2 = scanner.nextInt();
                        scanner.nextLine();
                        String decrypted2 = caesarDecrypt(text2, shift2);
                        System.out.println("Decrypted:" + decrypted2);
                        break;

                    case 3:
                        System.out.println("Enter text to encrypt:");
                        String text3 = scanner.nextLine();
                        System.out.println("Enter key:");
                        String key3 = scanner.nextLine();
                        String encrypted3 = xorCipher(text3, key3);
                        System.out.println("Encrypted:" + encrypted3);
                        break;

                    case 4:
                        System.out.println("Enter the text to decrypt:");
                        String text4 = scanner.nextLine();
                        System.out.println("Enter key:");
                        String key4 = scanner.nextLine();
                        String decrypted4 = xorCipher(text4, key4);
                        System.out.println("Decrypted:" + decrypted4);
                        break;

                    case 5:
                        System.out.println("Enter input filename:");
                        String inFile1 = scanner.nextLine();
                        System.out.println("Enter output filename:");
                        String outFile1 = scanner.nextLine();
                        System.out.println("Enter shift value(1-25):");
                        int shift5 = scanner.nextInt();
                        scanner.nextLine();

                        String content1 = readFile(inFile1);
                        String encryptedContent1 = caesarEncrypt(content1, shift5);
                        writeFile(outFile1, encryptedContent1);
                        System.out.println("File encypted successfully!");
                        break;

                    case 6:
                        System.out.println("Enter input filename:");
                        String inFile2 = scanner.nextLine();
                        System.out.println("Enter output filename:");
                        String outFile2 = scanner.nextLine();
                        System.out.println("Enter shift value(1-25):");
                        int shift6 = scanner.nextInt();
                        scanner.nextLine();
                        String content2 = readFile(inFile2);
                        String decryptedContent2 = caesarDecrypt(content2, shift6);
                        writeFile(outFile2, decryptedContent2);
                        System.out.println("File decrypted successfully!");
                        break;

                    case 7:
                        System.out.println("Enter input filename:");
                        String inFile3 = scanner.nextLine();
                        System.out.println("Enter output filename:");
                        String outFile3 = scanner.nextLine();
                        System.out.println("Enter key:");
                        String key7 = scanner.nextLine();

                        String content3 = readFile(inFile3);
                        String encryptedContent3 = xorCipher(content3, key7);
                        writeFile(outFile3, encryptedContent3);
                        System.out.println("File encrypted successfully!");
                        break;

                    case 8:
                        System.out.println("Enter input filename:");
                        String inFile4 = scanner.nextLine();
                        System.out.println("Enter output filename:");
                        String outFile4 = scanner.nextLine();
                        System.out.println("Enter key:");
                        String key8 = scanner.nextLine();

                        String content4 = readFile(inFile4);
                        String decryptedContent4 = xorCipher(content4, key8);
                        writeFile(outFile4, decryptedContent4);
                        System.out.println("File decrypted successfully!");
                        break;

                    case 9:
                        System.out.println("Goodbye!");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid option. Please try again.");

                }
            } catch (IOException e) {
                System.out.println("File error:" + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error:" + e.getMessage());
                scanner.nextLine();//Clear invalid input
            }
        }
    }
}
