public class sumx {
    public static void main(String[] args) {
        int n = 3;
        int arr[] = {1, 2, 3};
        int sum = 0;
        for(int i = 0; i < n; i++){
            sum += arr[i];
        }
        int x = (sum + n - 1) / n; 
        System.out.println("The value of x is: " + x);
}
}


/*
You are given an integer n representing the size of an array and n integers as array elements.
Calculate the minimum integer value x such that the sum of all elements in the array is less than or equal to n × x.

Return the value of x.

Input 

First line: An integer n (size of the array)

Second line: n space-separated integers representing the array elements

Output

Print a single integer — the minimum value of x satisfying
sum ≤ n × x



Example
Input
3
1 2 3
               Here 6<=3*2
Output
2

*/ 