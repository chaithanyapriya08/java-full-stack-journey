package Day_01;
import java.util.*;
public class Day_1{
public static void main (String[] args){
    Scanner sc= new Scanner (System.in);
//     int a=sc.nextInt();
//     int b=sc.nextInt();
//     int c=sc.nextInt();
//     if(a>b &&  a>c){
//         System.out.println("The Largest number of Three  Digits is " + a);
//     }
    
//        else  if(b>a &&  b>c){
//         System.out.println("The Largest number of Three  Digits is " + b);
//     }

//     else{
//          System.out.println("The Largest number of Three  Digits is " + c);
//     }
//     sc.close();
// }
// }
// ternary
// int largest = (a > b) ? a : b;
// largest = (largest > c) ? largest : c;
// System.out.println("Largest number: " + largest);


// int largest = Math.max(a, Math.max(b, c));
// System.out.println("Largest number: " + largest);

// int[] arr = {a, b, c};
// Arrays.sort(arr);
// System.out.println("Largest number: " + arr[2]);


// Leap year conditions

// There are three rules:
// 1. If a year is divisible by 400, it is a leap year.
// 2. If a year is divisible by 100, it is NOT a leap year.
// 3. If a year is divisible by 4, it is a leap year.


    // int a=sc.nextInt();
    // if(a%400==0 || a%4==0 && a%400==0){
    //     System.out.println("Leap Year");
    // }
    // else{
    //      System.out.println("Leap Year");
    // }
 
//     int a=sc.nextInt();
//     if (a%2==0){
//     System.out.println("Even");
//     }
//     else{
//         System.out.println("odd");
//     }

//     while(a>0){
//         a=a-2;
//     }
//     if(a==0){
//           System.out.println("Even");
//     }
//     else{
//           System.out.println("odd");
//     }


//     if(a&1 == 0){
//         System.out.println("Even");
//     }
//     else{
//         System.out.println("Odd");
//     }

// // Recursive fun use for Negative numbers
//     static boolean isEven(int a) {
//     if (a == 0) {
//         return true;
//     }

//     if (a == 1 || a == -1) {
//         return false;
//     }

//     return isEven(a > 0 ? a - 2 : a + 2);
// }


char ch=sc.next().charAt(0);
if(ch == 'a'|| ch == 'i' || ch == 'e'  || ch == 'o' || ch == 'u' ){
    System.out.println("vowels");
}
else{
    System.out.println("consonants");
}

sc.close();

}
}