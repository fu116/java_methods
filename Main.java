



import java.util.Scanner;

public class Main {
public static void  main(String [] args){


Scanner Input =new Scanner(System.in);

System.out.println("enter a number : ");
int num= Input.nextInt();

int value=Compare(num);

if (value==0) {
    System.out.println("You entered zero");
}else{
 System.out.printf("input is given  the input is %d  after increament", value);
}
Input.close();
}
    
static int Compare(int num) {

    if (num==0){
      return num;
    }else{
       return ++num;

    }
}


}

// squaring a number

// public class Main{
    // import java.util.Scanner;
    // public class Main{
    // public static void main(String [] args){
    
    // Scanner Input =new Scanner(System.in);
    
    // int num;
    // System.out.println("🥰welcome to Square number !🥰");
    
    // System.out.println("Enter the number: ");
    // num=Input.nextInt();
    // SquareNumber(num);
    
    
    
    // }
    
    // static void SquareNumber(int num){
        
    //     int value=(num)*(num);
    //     System.out.printf("the square of %d  is %d ",num,value );
        
    // }
    
    // }
    
    
    
    
    // adding two numbers

// public static void main(String [] args){

// Scanner input = new Scanner(System.in);
// int a;
// int b;
// System.out.println("Enter the first number: ");
// a=input.nextInt();
// System.out.println("Enter the second number: ");
// b=input.nextInt();


//  int sum= a+b;
// System.out.println("sum =" + sum );

// }


// }


// checking even or odd

// public class Main{
// public static void main(String[] args){

//  Scanner Input= new Scanner (System.in);

// double num;
// System.out.print("Enter a number: ");
// num=Input.nextDouble();

// boolean value=Modulus(num);

// if (value) {
//     System.out.println("you have enterd an even number");
// }
// else{
//     System.out.println("you have enterd an odd number");
// }
// }
// static boolean Modulus(double num){

// if (num%2 == 0) {
//     return true;
// }
// else{

//      return false;
// }

// }
// }























































































































