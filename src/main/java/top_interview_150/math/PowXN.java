package top_interview_150.math;

public class PowXN {
    public double myPow(double x, int n) {
        return myPowUtility(x, n);
    }

    // binary exponentiation:
    public double myPowUtility(double x, long n) {
        if (n == 0) return 1;
        else if (n == 1) return x;
        else if (n < 0) return myPowUtility(1 / x, -n);

        if (n % 2 == 0) return myPowUtility(x * x, n / 2);
        else return x * myPowUtility(x * x, (n - 1) / 2);
    }

    // time limit exceeded:
    public double myPow2(double x, int n) {
        if (n < 0) return myPow(1 / x, -n);

        double result = 1;
        while (n != 0) {
            result *= x;
            n--;
        }

        return result;
    }
}
