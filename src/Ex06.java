import java.util.ArrayList;
import java.util.List;

public class Ex06 {
    record Dir(int a, int b) {
    }

    public static void main(String[] args) {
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

        n = 3;
        num = 1;
        arr = new int[n][n];
        Dir dir;
        int index = 0;
        int currentIndex = 0;
        // 예외 1 들어가는 자리
        arr[x][y] = 1; // x = 0, y = 0

        // [+2,+2,-2,-1,+1]
        // y 2증가 ----------------------------------
        currentIndex = index % 4;
        index++;
        dir = dirs.get(currentIndex); // 오른쪽

        x = x + dir.a;
        y = y + dir.b;
        arr[x][y] = ++num; // x = 0, y = 1

        x = x + dir.a;
        y = y + dir.b;
        arr[x][y] = ++num; // x = 0, y = 2

        // x 2증가 -------------------------------------
        currentIndex = index % 4;
        index++;
        dir = dirs.get(currentIndex); // 아래쪽

        x = x + dir.a;
        y = y + dir.b;
        arr[x][y] = ++num; // x = 1, y = 2

        x = x + dir.a;
        y = y + dir.b;
        arr[x][y] = ++num; // x = 2, y = 2

        // y 2감소 ----------------------------------------
        currentIndex = index % 4;
        index++;
        dir = dirs.get(currentIndex); // 왼쪽

        x = x + dir.a;
        y = y + dir.b;
        arr[x][y] = ++num; // x = 2, y = 1

        x = x + dir.a;
        y = y + dir.b;
        arr[x][y] = ++num; // x = 2, y = 0

        // x 1 감소 ---------------------------------------
        currentIndex = index % 4;
        index++;
        dir = dirs.get(currentIndex); // 위쪽

        x = x + dir.a;
        y = y + dir.b;
        arr[x][y] = ++num; // x = 1, y = 0

        // y 1 증가 ----------------------------------------
        currentIndex = index % 4;
        index++;
        dir = dirs.get(currentIndex); // 오른쪽

        x = x + dir.a;
        y = y + dir.b;
        arr[x][y] = ++num; // x = 1, y = 1

        /// /////////////////////////////////////////////

        n = 4;
        num = 0;
        arr = new int[n][n];
        arr[0][0] = ++num;
        arr[0][1] = ++num;
        arr[0][2] = ++num;
        arr[0][3] = ++num;
        arr[1][3] = ++num;
        arr[2][3] = ++num;
        arr[3][3] = ++num;
        arr[3][2] = ++num;
        arr[3][1] = ++num;
        arr[3][0] = ++num;
        arr[2][0] = ++num;
        arr[1][0] = ++num;
        arr[1][1] = ++num;
        arr[1][2] = ++num;
        arr[2][2] = ++num;
        arr[2][1] = ++num;
        arr[1][1] = ++num;


    }
}
