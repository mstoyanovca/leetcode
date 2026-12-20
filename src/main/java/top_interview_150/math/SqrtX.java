package top_interview_150.math;

public class SqrtX {
    public int mySqrt(int x) {
        int left = 0;
        int right = x;

        while (left <= right) {
            long middle = left + (right - left) / 2;
            if (middle * middle == x || middle * middle < x && (middle + 1) * (middle + 1) > x) {
                return (int) middle;
            }

            if (middle * middle > x) {
                right = (int) (middle - 1);
            } else {
                left = left + 1;
            }
        }

        return -1;
    }
}
