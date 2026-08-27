import java.util.Scanner;

//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String input = scanner.nextLine().trim();
        try {
            int count = Integer.parseInt(input);
            System.out.println("프로젝트: " + count);
        } catch (NumberFormatException e) {
            System.out.println("정수로 입력해 주세요.");
        }
    }
}