import java.util.Scanner;

public class FinalNumberGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int answer = (int) (Math.random() * 100) + 1;

        while (true) {
            System.out.print("숫자 입력(1~100): ");
            int guess = scanner.nextInt();

            if (guess < answer) {
                System.out.println("더 큰 수를 입력해주세요.");
            } else if (guess > answer) {
                System.out.println("더 작은 수를 입력해주세요.");
            } else {
                break;
            }
        }
        System.out.println("게임을 종료합니다.");
    }
}
