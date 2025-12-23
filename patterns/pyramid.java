package patterns;
/*
Python equivalent:

n = 20
for i in range(n):
    # Leading spaces
    print(" " * (n - i - 1), end="")
    # Numbers with a space, repeated i+1 times
    for _ in range(i + 1):
        print(f"{i + 1} ", end="")
    print()
*/
public class pyramid {
    public static void main(String[] args) {
        int n = 20;
        for(int i =0; i<n; i++) {
            for(int j=n-i; j>1; j--) {
                System.out.print(" ");
            }
            for(int k=0; k<=i; k++) {
                System.out.print(i+ 1 + " ");
            }
            System.out.println();
        }
    }
}
