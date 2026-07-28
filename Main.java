import java.io.*;
import java.util.*;

public class Main {

    // Fast Input
    static class FastScanner {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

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

    static final long MOD = 1_000_000_007L;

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

    // Binary Exponentiation
    static long power(long a, long b) {
        long ans = 1;
        while (b > 0) {
            if ((b & 1) == 1)
                ans *= a;
            a *= a;
            b >>= 1;
        }
        return ans;
    }

    // Modular Exponentiation
    static long modPower(long a, long b) {
        long ans = 1;
        a %= MOD;
        while (b > 0) {
            if ((b & 1) == 1)
                ans = (ans * a) % MOD;
            a = (a * a) % MOD;
            b >>= 1;
        }
        return ans;
    }

    // Solve Function
    static void solve() throws Exception {

        // Write your solution here

    }

    public static void main(String[] args) throws Exception {

        int T = 1;

        // Uncomment if multiple test cases
        // T = fs.nextInt();

        while (T-- > 0)
            solve();

        out.flush();
    }
}
