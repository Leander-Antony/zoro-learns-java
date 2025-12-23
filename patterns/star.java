package patterns;

public class star {
    public static void main(String[] args) {
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 7; j++){
                if(i == 0 && j % 3 !=0 || i == 1 && j % 3 == 0 || i - j ==2 || i + j == 8){
                    System.out.print(" * ");
                }
                else{
                    System.out.print("   ");
                }
            }
            System.out.println();
        }
    }
}


// for i in range(6):
//     for j in range(7):
//         row = ""
//         if (i == 0 and j % 3 != 0) or (i == 1 and j % 3 == 0) or (i - j == 2) or (i + j == 8):
//             row += " * "
//         else:
//             row += "   "
//         print(row, end="")
//     print()