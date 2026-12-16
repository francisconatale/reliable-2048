package absolute;

public class Absolute {

    public static int abs(int x) {
        if (x < 0) {
            return -x;
        }
        return x;
    }

    public static void main(String[] args) {
        int[] inputs = { -100, -10, -1, 0, 1, 10, 100 };
        for (int x : inputs) {
            abs(x);
        }
    }
}
