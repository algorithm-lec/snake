public class StepUtil {
    public static void main(String[] args) {
        // n = 3 {2,2,2,1,1}
        // n = 4 {3,3,3,2,2,1,1}
        // n = 5 {4,4,4,3,3,2,2,1,1}

        int n = 5;

        int size = 2 * n - 1;
        int[] steps = new int[size];

        steps[0] = n - 1;
        for (int i = 1; i < steps.length; i = i + 2) {
            steps[i] = n - 1;
            if (i + 1 == steps.length) break;
            steps[i + 1] = steps[i];
            n--;
        }

        for (int i = 0; i < steps.length; i++) {
            System.out.println(steps[i]);
        }

    }
}
