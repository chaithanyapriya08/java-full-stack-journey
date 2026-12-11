import java.util.*;
public class Practice {
    public static void main(String[] args) {
        Scanner sc= new  Scanner(System.in);
        //  int n=sc.nextInt();
        //  int rev=0;
        //  while(n!=0){
        //     int dig=n%10;
        //     rev=rev*10+dig;
        //     n=n/10;
        //  }
        //  System.out.println(rev);
        //  sc.close();


        //  double c=sc.nextDouble();
        //  double f=(c*9/5)+32;
        //  System.out.println("c to f:" + f);

        //  double fahrenheit =sc.nextDouble();
        //  double celcius =(fahrenheit -32)* 5/9;
        //  System.out.println("f to c:"+ celcius);

        //  int n=sc.nextInt();
        //  int sum=0;
        //  for(int i=0;i<=n;i++){
        //     sum+=i;
        //  }
        //  System.out.println("sum of n natural numbers:" + sum);


        // int n=sc.nextInt();
        // int original=n;
        // int f=1;
        // while(n>=1){
        //     f=f*n;
        //     n--;
        // }
        // System.out.println("Factorial of n" + original+ "is" + f);


    //     int n=sc.nextInt();
    //     int count = 0;
    //     while(n!=0){
    //         int digits=n%10;
    //         count ++;
    //         n/=10;
    //     }
    //    System.out.println("number of digits is " + count );


    // int n=sc.nextInt();
    // int original=n;
    // int reverse=0;
    // while(n!=0){
    //     int dig=n%10;
    //      reverse = reverse * 10 + dig;
    //      n/=10;   
    // }
    // if(original == reverse){
    //     System.out.println("Palindrome Number");
    // }
    // else{
    //      System.out.println("Not Palindrome Number");
    // }


    // int n=sc.nextInt();
    // int sum=0;
    // int a=0;
    // int b=1;
    // for(int i=1;i<=n;i++){
    //     System.out.print(a);
    //     sum=a+b;
    //     a=b;
    //     b=sum;

    // }
  // int i=1;
    // while(i<=n){
    //     System.out.print(a + " ");
    //     sum=a+b;
    //      a=b;
    //     b=sum;
    //    i++;
       
    // }
  


    // int n=sc.nextInt();
    //  boolean isPrime=true;
    // if(n<=1){
    //    isPrime=false;
    // }
    // else{
       
    //     for (int i = 2; i < Math.sqrt(n); i++) {
    //         if(n%i==0){
    //             isPrime=false;
    //             break;
    //         }
            
    //     }
    //     if(isPrime){
    //         System.err.println("Prime");
    //     }
    //     else{
    //          System.err.println("Not Prime");
    //     }
    // }


      //From range 2 to 4
       int n=sc.nextInt();
      for(int i=2;i<= n;i++){
        boolean isPrime=true;
        for(int j=2;j<=Math.sqrt(i);j++){
            if(i%j==0){
                isPrime=false;
                break;
            }
        }
        if(isPrime){
        System.out.print(i+ " ");

        }
      }


      class Solution {
    static boolean isPrime(int n) {
        // code here
     
        if(n<=1){
            return false;
        }
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
              return false;
            }
        }
       return true;
    }
}

    }
}
