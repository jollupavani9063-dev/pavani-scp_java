import java.io.*;
import java.util.*;

public class Main {

   
    static class FastScanner {
        private final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        private StringTokenizer st;

        String next() throws IOException {
            while (st == null || !st.hasMoreElements()) {
                st = new StringTokenizer(br.readLine());
            }
            return st.nextToken();
        }

        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }

        long nextLong() throws IOException {
            return Long.parseLong(next());
        }

        double nextDouble() throws IOException {
            return Double.parseDouble(next());
        }

        String nextLine() throws IOException {
            return br.readLine();
        }
    }

    static FastScanner fs = new FastScanner();
    static PrintWriter out = new PrintWriter(System.out);

    static final long MOD = 1_000_000_007;
    static final long INF = Long.MAX_VALUE;

    // GCD
    static long gcd(long a, long b) {
        while (b != 0) {
            long temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    // LCM
    static long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }

    // Fast Power
    static long power(long a, long b) {
        long result = 1;
        while (b > 0) {
            if ((b & 1) == 1)
                result = (result * a) % MOD;
            a = (a * a) % MOD;
            b >>= 1;
        }
        return result;
    }

    // Solve Function
    static void solve() throws Exception {

    }

    public static void main(String[] args) throws Exception {

        int T = 1;
        // Uncomment if multiple test cases
        // T = fs.nextInt();

        while (T-- > 0) {
            solve();
        }

        out.flush();
    }
}
