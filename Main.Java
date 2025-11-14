//Ezzah 
//Block 2
//Program27
/*This program will calculate the average*/

import java.util.Scanner;
public class Program27

{ 
    public static void main(String args []) {
    Scanner sc = new Scanner(System.in);
        
    int totalNum = 9;       //totalNum
    int sum = 0;            //sum
    int num;                //num
    double average;         //average
    
    for (int j = 1; j <= totalNum; j++) {
            System.out.print("Enter Score " +j+ ": ");
            num = sc.nextInt();
            sum += num;
        }
    average = sum / totalNum;
    
    System.out.print("The average is: " +average);
    }
}
