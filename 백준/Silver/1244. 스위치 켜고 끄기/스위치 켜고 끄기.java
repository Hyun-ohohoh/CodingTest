import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());

        int[] arr = new int[n+1];
        for(int i = 1; i <= n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int student = Integer.parseInt(br.readLine());

        for(int i = 0; i < student; i++) {
            st = new StringTokenizer(br.readLine());
            int gender = Integer.parseInt(st.nextToken());
            int num = Integer.parseInt(st.nextToken());

            if(gender == 1) {
                for(int j = 1; j <= n; j++) {
                    if(j % num == 0) {
                        if(arr[j] == 1) {
                            arr[j] = 0;
                        } else if(arr[j] == 0) {
                            arr[j] = 1;
                        }
                    }
                }
            } else {
                if(arr[num] == 1) {
                    arr[num] = 0;
                } else if(arr[num] == 0) {
                    arr[num] = 1;
                }

                int left = num - 1;
                int right = num + 1;
                while(left >= 1 && right <= n) {
                    if(arr[left] == arr[right]) {
                        if(arr[left] == 1) {
                            arr[left] = 0;
                            arr[right] = 0;
                        } else {
                            arr[left] = 1;
                            arr[right] = 1;
                        }
                    } else {
                        break;
                    }

                    left -= 1;
                    right += 1;
                }
            }
        }

        for(int i = 1; i <= n; i++) {
            System.out.print(arr[i] + " ");
            if(i % 20 == 0) {
                System.out.println();
            }
        }

    }
}
