import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {

    public static void main(String[] args) throws IOException {
		/*
		   아래의 메소드 호출은 앞으로 표준 입력(키보드) 대신 input.txt 파일로부터 읽어오겠다는 의미의 코드입니다.
		   여러분이 작성한 코드를 테스트 할 때, 편의를 위해서 input.txt에 입력을 저장한 후,
		   이 코드를 프로그램의 처음 부분에 추가하면 이후 입력을 수행할 때 표준 입력 대신 파일로부터 입력을 받아올 수 있습니다.
		   따라서 테스트를 수행할 때에는 아래 주석을 지우고 이 메소드를 사용하셔도 좋습니다.
		   단, 채점을 위해 코드를 제출하실 때에는 반드시 이 메소드를 지우거나 주석 처리 하셔야 합니다.
		 */
        //System.setIn(new FileInputStream("/Users/hyun-oh/Downloads/sample_input.txt"));

		/*
		   표준입력 System.in 으로부터 스캐너를 만들어 데이터를 읽어옵니다.
		 */
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T;
        T = Integer.parseInt(br.readLine());
		/*
		   여러 개의 테스트 케이스가 주어지므로, 각각을 처리합니다.
		*/

        for (int test_case = 1; test_case <= T; test_case++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int oneDay = Integer.parseInt(st.nextToken());
            int oneMonth = Integer.parseInt(st.nextToken());
            int threeMonth = Integer.parseInt(st.nextToken());
            int oneYear = Integer.parseInt(st.nextToken());

            int[] arr = new int[12];
            st = new StringTokenizer(br.readLine());
            for(int i = 0; i < 12; i++) {
                arr[i] = Integer.parseInt(st.nextToken());
            }

            // month - 3이 음수일 수 있기떄문에 3 + 12 배열
            int[] dp = new int[15];
            dp[3] = Math.min(arr[0] * oneDay, oneMonth);
            for(int i = 4; i < 15; i++) {
                dp[i] = Math.min(dp[i-1] + arr[i-3] * oneDay, dp[i-1] + oneMonth);
                dp[i] = Math.min(dp[i], dp[i-3] + threeMonth);
            }

            dp[14] = Math.min(dp[14], oneYear);

            System.out.println("#" + test_case + " " + dp[14]);
        }
    }
}
