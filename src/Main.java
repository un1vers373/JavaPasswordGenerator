import java.util.Random;
import java.util.Scanner;

void main() {
    Scanner scanner = new Scanner(System.in);
    Random random = new Random();

    String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*";

    System.out.print("Введите длину пароля (от 8 символов): ");
    int length = scanner.nextInt();

    if (length < 8) {
        System.out.println("Ошибка: длина пароля должна быть не меньше 8 символов.");
    } else {
        StringBuilder password = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int randomIndex = random.nextInt(chars.length());
            password.append(chars.charAt(randomIndex));
        }

        System.out.println("Ваш пароль: " + password);
    }
    scanner.close();
}
