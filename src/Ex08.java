import java.util.ArrayList;
import java.util.List;

public class Ex08 {
    record Dir(int a, int b) {
    }

    public static void main(String[] args) {
        // 1. 초기화
        int n = 0;
        int num = 0;
        int x = 0;
        int y = 0;
        int[][] arr;

        // 0,1 -> 1,0 -> 0,-1 -> -1,0
        List<Dir> dirs = new ArrayList<>();
        dirs.add(new Dir(0, 1)); // 오른쪽
        dirs.add(new Dir(1, 0)); // 아래쪽
        dirs.add(new Dir(0, -1)); // 왼쪽
        dirs.add(new Dir(-1, 0)); // 위쪽

        // 2. N = 3 일때, 달팽이
        n = 3;
        num = 1;
        arr = new int[n][n];
        Dir dir;
        int index = 0;
        int currentIndex = 0;
        int[] steps = {2, 2, 2, 1, 1}; // 3일때 사용하는 스텝


        // 2-1. 예외
        // 예외 1 들어가는 자리
        // [3,2,2,1,1]
        arr[x][y] = 1; // x = 0, y = 0

        // [+2,+2,-2,-1,+1]
        // y 2증가 ----------------------------------

        // 2-2. 공통 모듈
        for (int k = 0; k < steps.length; k++) {
            currentIndex = index % 4;
            index++;
            dir = dirs.get(currentIndex); // 오른쪽

            for (int i = 0; i < steps[k]; i++) {
                x = x + dir.a;
                y = y + dir.b;
                arr[x][y] = ++num;
            }
        }

        // 출력
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

    }
}
