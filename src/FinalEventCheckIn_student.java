import java.util.Scanner;

class StudentEntry {
    String studentId;
    String name;
}

public class FinalEventCheckIn_student {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentEntry[] entries = new StudentEntry[5];

        while (true) {
            System.out.println("\n[취업 특강 접수]");
            System.out.println("1 신청  2 명단  3 취소  4 현황  0 종료");
            System.out.print("선택: ");
            String menu = scanner.nextLine().trim();

            if (menu.equals("0")) {
                System.out.println("프로그램을 종료합니다.");
                break;
            }

            switch (menu) {
                case "1":
                    System.out.print("학번: ");
                    String studentId = scanner.nextLine().trim();
                    System.out.print("이름: ");
                    String name = scanner.nextLine().trim();

                    // TODO 1. 빈 학번이나 빈 이름은 거절하세요.
                    if(studentId.isEmpty() || name.isEmpty()) break;

                    // TODO 2. 같은 학번이 이미 있는지 배열 전체를 확인하세요.
                    for (StudentEntry studentEntry : entries) {
                        if (studentEntry != null && studentEntry.studentId.equals(studentId)) {
                            boolean duplicate = false;
                            break;
                        }
                    }
                    // TODO 3. null인 첫 칸을 찾고 StudentEntry 객체를 저장하세요.
                    int emptyIndex = -1;
                    for(int i = 0; i < entries.length; i++) {
                        if(entries[i] == null) {
                            StudentEntry newStudent = new StudentEntry();
                            newStudent.studentId = studentId;
                            newStudent.name = name;

                            entries[i] = newStudent;
                            emptyIndex = i;
                            break;
                        }
                    }

                    // TODO 4. 다섯 칸이 모두 찼다면 정원 마감을 출력하세요.
                    if(emptyIndex == -1) {
                        System.out.println("정원이 마감");
                        break;
                    }
                    break;

                case "2":
                    // TODO 5. null을 건너뛰며 위치, 학번, 이름을 출력하세요.
                    // 아무도 없으면 "등록된 신청자가 없습니다."를 출력하세요.
                    int displayed = 0;
                    for(int i = 0; i < entries.length; i++) {
                        if(entries[i] != null) {
                            displayed = 1;
                            System.out.println((i+1) + "번 " + entries[i].studentId + " " + entries[i].name);
                        }
                    }
                    if(displayed == 0)
                        System.out.println("등록된 신청자가 없습니다.");
                    break;

                case "3":
                    System.out.print("취소할 학번: ");
                    String cancelId = scanner.nextLine().trim();
                    // TODO 6. 학번을 찾아 해당 칸에 null을 넣으세요.
                    // 없는 학번이라면 그 사실을 알려 주세요.
                    int cancelIndex = -1;
                    for(int i = 0; i < entries.length; i++) {
                        if(entries[i] != null && entries[i].studentId.equals(cancelId)) {
                            cancelIndex = i;
                            System.out.println(entries[i].name + " 학생이 신청을 취소함");
                            entries[i] = null;
                            break;
                        }
                    }
                    if(cancelIndex == -1)
                        System.out.println("해당 학번의 신청이 없습니다.");
                    break;

                case "4":
                    int studentCount = 0;
                    int emptySeat = 0;
                    // TODO 7. null이 아닌 칸을 세어 현재 인원과 남은 자리를 출력하세요.
                    for (StudentEntry entry : entries) {
                        if (entry != null) {
                            studentCount++;
                        }
                    }
                    emptySeat = entries.length - studentCount;

                    System.out.println("현재 인원: " + studentCount + "명");
                    System.out.println("남은 자리: " + emptySeat + "개");
                    break;

                default:
                    System.out.println("0부터 4까지 선택하세요.");
            }
        }
    }
}
