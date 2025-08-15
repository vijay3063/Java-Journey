public class AnotherProject {
    public static void main(String[] args) {
        int n = 5;
        PrintFunc(n);
    }

    public static void PrintFunc(int n) {
        if (n == 0) {
            return;
        }
        PrintFunc(n -1);
        System.out.println(n + "th Print of the PrintFunc");
    }
}
