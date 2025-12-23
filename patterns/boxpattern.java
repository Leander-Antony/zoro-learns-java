package patterns;
/*
Python equivalent:

n = 4  # Size of the box
for i in range(n):
    row = ""
    for j in range(n):
        if i == 0 or i == n - 1 or j == 0 or j == n - 1:
            row += "* "
        else:
            row += "  "
    print(row)
*/
class boxpattern {
    public static void main(String[] args) {
        int n = 4; // Size of the box

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 || i == n-1 || j == 0 || j == n-1) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}