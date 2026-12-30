//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {

    static int remaining(int capacity, int reserved) {
        return capacity - reserved;
    }

    static boolean canReserve(int capacity, int reserved) {
        return reserved < capacity;
    }

    static String status(int capacity, int reserved) {
        int left = remaining(capacity, reserved);
        if (left < 1) {
            return "마감";
        } else if (left == 1) {
            return "마감 임박";
        } else {
            return "예약 가능";
        }
    }

    static double fillRate(int capacity, int reserved) {
        return (double) reserved / capacity * 100;
    }

    public static void main(String[] args) {
        String className = "요가"; // 문자열
        int capacity = 3; // 정수
        int reserved = 2;
        boolean open = true;  //참/거짓
        System.out.println(className + "정원:" + capacity);

        String a = "요가";
        String b = new String("요가");
        System.out.println(a == b);
        System.out.println(a.equals(b));


        if (open && reserved < capacity) {
            System.out.println("예약 가능");
        } else {
            System.out.println("예약 불가");
        }

        for (int i = 1; i <= capacity; i++) {
            System.out.println(i + "빈 자리");
        }
        System.out.println("남은 자리: " + remaining(capacity, reserved));
        System.out.println("예약 상황: " + status(capacity, reserved));
        System.out.println("예약률: " + fillRate(capacity, reserved));

    }


}
