package patterns;
/*
Python equivalent:

n = 5  # Height of the reverse pyramid
for i in range(n, 0, -1):
    # Leading spaces
    print(" " * (n - i), end="")
    # Stars with trailing space, repeated i times
    for _ in range(i):
        print("* ", end="")
    print()
*/
public class reversepyramid {
    public static void main(String[] args) {
        int n = 5; // Height of the reverse pyramid

        for (int i = n; i >= 1; i--) {
            for (int j = 0; j < n - i; j++) {
                System.out.print(" ");
            }
            for (int k = 0; k < i; k++) { // k < (2 * i -1)
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
