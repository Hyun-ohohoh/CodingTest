import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());
        input = new int[n];
        for(int i = 0; i < n; i++) {
            input[i] = Integer.parseInt(st.nextToken());
        }

        int[] arr = new int[n];
        boolean[] used = new boolean[n+1];
        permutation(arr, used, 0, n);
    }

    static int[] input;

    static void permutation(int[] arr, boolean[] used, int step, int n) {
        if(step == n) {
            boolean satisfy = true;
            for(int i = 0; i < n; i++) {
                int height = arr[i];
                int inputTaller = input[height-1];

                int taller = 0;
                for(int j = 0; j <= i; j++) {
                    if(arr[j] > height) {
                        taller += 1;
                    }
                }

                if(taller != inputTaller) {
                    satisfy = false;
                    break;
                }
            }

            if(satisfy) {
                for(int i = 0; i < n; i++) {
                    System.out.print(arr[i] + " ");
                }
            }
            return;
        }

        for(int i = 1; i <= n; i++) {
            if(!used[i]) {
                arr[step] = i;
                used[i] = true;
                permutation(arr, used, step+1, n);
                used[i] = false;
            }
        }
    }
}
