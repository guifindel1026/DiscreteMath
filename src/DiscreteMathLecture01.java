//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class DiscreteMathLecture01 {
    public static void main(String[] args) {
        //TIP 캐럿을 강조 표시된 텍스트에 놓고 <shortcut actionId="ShowIntentionActions"/>을(를) 누르면
        // IntelliJ IDEA이(가) 수정을 제안하는 것을 확인할 수 있습니다.
//        System.out.print("N의 값을 지정하세요.");

//        for (int i = 1; i <= 5; i++) {
//            //TIP <shortcut actionId="Debug"/>을(를) 눌러 코드 디버그를 시작하세요. 1개의 <icon src="AllIcons.Debugger.Db_set_breakpoint"/> 중단점을 설정해 드렸습니다
//            // 언제든 <shortcut actionId="ToggleLineBreakpoint"/>을(를) 눌러 중단점을 더 추가할 수 있습니다.
//            System.out.println("i = " + i);
//        }
//        Scanner sc = new Scanner(System.in);

//        int N = sc.nextInt();


//        for (int i = 1; i <= 14; i++) {
//            int N = i;
//            int M = 1;
//            int F = 1;
//
//            while(true) {
//                F = F * M;
//                if(M == N) {
//                    break;
//                } else {
//                    M = M + 1;
//                }
//            }
//            System.out.printf("N이 %d일 때 F는 = %d\n",N, F);
//        }

        for(int i = 2; i <= 4; i++) {
            for(int j = i; j <= 5; j++) {
                System.out.print("*");
            }
            System.out.print("/");
        }

        int x = 4;
        while(x >= 1 ) {
            System.out.print(x);
            x = x-1;
        }
        System.out.print("fire");

    }
}