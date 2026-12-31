// boiler plate
public class JavaBasics{
    public static void main (String args [] ){
        System.out.print("Hello World");
    }
}

// println
public class JavaBasics{
    public static void main (String args [] ){
        System.out.println("Hello World");
        System.out.println("Hello World");
    }
}

// "\n"
public class JavaBasics{
    public static void main (String args [] ){
        System.out.println("Hello World \nHellooo");
        System.out.println("Hello World");
    }
}

// print *
public class JavaBasics{
    public static void main (String args [] ){
        System.out.println("**** \n*** \n** \n*");
    }
}

// int
public class JavaBasics{
    public static void main (String args [] ){
        int a = 10;
        int b = 50;
        String name = "tony stark";
        System.out.println(a);
        System.out.println(b);
        System.out.println(name);
    }
}

// data types
public class JavaBasics{
    public static void main (String args [] ){
        byte b = 8;
        System.out.println(b);
        char ch = 'a';
        System.out.println(ch);
        boolean var = true;
        float price = 11.11;
        int num = 23;
        // long
        // double
        short n = 240;
    }
}

// sum a & b
public class JavaBasics{
    public static void main (String args [] ){
        int a = 40;
        int b = 90;
        int sum = a + b;
        System.out.println(sum);
    }
}

// next()
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        Scanner sc = new Scanner (System.in);
        String input = sc.next();
        System.out.println(input);
    }
}

// nextLine()
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        Scanner sc = new Scanner (System.in);
        String name = sc.nextLine();
        System.out.println(name);
    }
}

// nextInt()
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        Scanner sc = new Scanner (System.in);
        int num = sc.nextInt();
        System.out.println(num);
    }
}

// nextFloat()
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        Scanner sc = new Scanner (System.in);
        float price = sc.nextFloat();
        System.out.println(price);
    }
}

// sum a & b with user input
import java.util.*;
public class JavaBasics{
    public static void main (String args []){
        Scanner sc = new Scanner (System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int sum = a + b;
        System.out.println(sum);
    }
}

// product a & b with user input
import java.util.*;
public class JavaBasics{
    public static void main (String args []){
        Scanner sc = new Scanner (System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int product = a * b;
        System.out.println(product);
    }
}

// area of circle with user input
import java.util.*;
public class JavaBasics{
    public static void main (String args []){
        Scanner sc = new Scanner (System.in);
        float r = sc.nextFloat();
        float area = 3.14f * r * r;
        System.out.println(area);
    }
}

//type casting
import java.util.*;
public class JavaBasics{
    public static void main (String args []){
        Scanner sc = new Scanner (System.in);
        float a = 23.57f;
        int b = (int) a;
        System.out.println(b);
    }
}

// arithmatic operators (binary)
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        int a = 40;
        int b = 90;
        System.out.println("sum = " +  (a+b));
        System.out.println("sub = " +  (a-b));
        System.out.println("mul = " +  (a*b));
        System.out.println("div = " +  (a/b));
        System.out.println("mod = " +  (a%b));
    }
}

// arithmatic operator (unary)
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        int a = 39;
        int b = ++a;
        int c = --a;
        int d = 55;
        int e = d++;
        int f = d--;
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(e);
        System.out.println(f);
    }   
}     

// relational operator
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        int a = 40;
        int b = 40;
        System.out.println((a==b));
        System.out.println((a!=b));
        System.out.println((a>b));
        System.out.println((a<b));
        System.out.println((a<=b));
        System.out.println((a>=b));
    }
}

// logical operator
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        System.out.println((3>2) && (6>4));
        System.out.println((3>2) && (6>9));
        System.out.println((3>2) || (6<4));
        System.out.println((3<2) || (6>9));
        System.out.println(!(6>9));
        System.out.println(!(6<9));
    }
}

// assignment operator
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        int a = 10;
        a+=10;
        int b = 12;
        b-=2;
        int c = 14;
        c*=2;
        int d = 16;
        d/=4;
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
    }
}

/*********** CONDITIONAL STATEMENTS ************/

// if-else statement
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        int age = 23;
        if (age > 13 && age < 18){
            System.out.println("teenager");
        }
        if (age >= 18){
            System.out.println("adult : can drive , vote");
        }
        else{
            System.out.println("not an adult")
        }
    }
}

// print largest of 2 no's
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        int a = 1;
        int b = 3;
        if (a > b){
            System.out.println("a is largest of 2 no's");
        }
        if (a = b){
            System.out.println("a is equal to b");
        }
        else{
            System.out.println("b is largest of 2 no's");
        }
    }
}

// print odd or even
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        Scanner sc = new Scanner (System.in);
        int num = sc.nextInt();
        if (num % 2 == 0){
            System.out.println("no is even");
        }
        else{
            System.out.println("no is odd");
        }
    }
}

//  else-if statement
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        int age = 23;
        if (age > 13 && age < 18){
            System.out.println("teenager");
        }
        else if (age >= 18){
            System.out.println("adult : can drive , vote");
        }
        else{
            System.out.println("not an adult")
        }
    }
}

// income example
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        Scanner sc = new Scanner (System.in);
        int income = sc.nextInt();
        int tax;
        if (income < 500000){
            tax = 0;
        }
        else if(income >= 500000 && income < 1000000){
            tax = (int) (income * 0.2);
        }
        else{
            tax = (int) (income * 0.3);
        }
        System.out.println("your tax is : " + tax);     
    }
}

// print largest of 3 no's
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        int a = 1;
        int b = 3;
        int c = 6
        if ((a >= b) && (a >= c)){
            System.out.println("a is largest of 3 no's");
        }
        else if (b >= c){
            System.out.println("b is largest of 3 no's");
        }
        else{
            System.out.println("c is largest of 3 no's");
        }
    }
}

// ternary operator
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        int num = 23;
        String type = ((num % 2) == 0) ? "even" : "odd" ;
        System.out.println(type);
    }
}

// pass or fail
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        int marks = 63;
        String reportcard =  marks >= 33 ? "pass" : "fail" ;
        System.out.println(reportcard);
    }
}

// switch
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        int num = 2;
        switch(num){
            case 1 : System.out.println("hii");
                break;
            case 2 : System.out.println("hello");
                break;
            case 3 : System.out.println("heyy");
                break;
            default : System.out.println("yoo");
        }
    }
}

// calc
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter a : ");
        int a = sc.nextInt();
        System.out.println("Enter b : ");
        int b = sc.nextInt();
        System.out.println("Enter operator : ");
        char operator = sc.next().charAt(0);
        switch(operator){
            case '+' : System.out.println(a + b);
                break;
            case '-' : System.out.println(a - b);
                break;
            case '*' : System.out.println(a * b);
                break;
            case '/' : System.out.println(a / b);
                break;
            case '%' : System.out.println(a % b);
                break;    
            default : System.out.println("Error!! enter correctly");
        }
    }
}

// leap yr
import java.util.*;
public class JavaBasics {
    public static void main(String args [] ) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input the year: ");
        int year = sc.nextInt();
        
        boolean x = (year % 4) == 0;
        boolean y = (year % 100) != 0;
        boolean z = ((year % 100 == 0) && (year % 400 == 0));

        if (x && (y || z)) {
            System.out.println(year + " is a leap year");
        } else {
        System.out.println(year + " is not a leap year");
        }
    }
}

/*********** LOOPS ************/

// while loop
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        int counter = 0;
        while (counter < 11){
            System.out.println("hello");
            counter++;
        }
    }
}

// print no's 0 to 10
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        int num = 0;
        while (num <= 10){
            System.out.print(num + " ");
            counter++;
        }
    }
}

// print no 1 to  n
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n : ");
        int n = nextInt();
        int sum = 0;
        int i = 1;
        while (i <= n){
            sum += i;
            i++;
        }
        System.out.println("sum is : " + sum); //extra space
    }
}

// print reverse of num
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        int num = 923688239
        while (num > 0){
            int Lastdigit = n % 10;
            System.out.println(Lastdigit + " ");
            n = n/10;
        }
    }
}

// or
import java.util.*;
public class JavaBasics{
    public static void main(String args []){
        int num = 83446547;
        int rev = 0;
        while(num > 0){
            int Lastdigit = n % 10;
            rev = (rev * 10) + Lastdigit;
            n = n/10;
        }
        System.out.println(rev);
    }
}

// for loop
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        for (int i=0 ; i<=10 ; i++){
            System.out.println("hello");
        }
    }
}

// print pattern *
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        for (int i=0 ; i<=4 ; i++){
            System.out.println("****");
        }
    }
}

// do while loop
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        int i = 1;
        do{
            System.out.println("hello");
            i++;
        } while(i >= 10);
    }
}

// break statement
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        for (int i=0 ; i<=10 ; i++){
            if(i == 7){
                break;
            }
            System.out.println(i);
        }
        System.out.println("im out of loop!!");
    }
}

// enter no till multiple of 10
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n : ");
        do{
            System.out.println("Enter your number : ");
            int n = sc.nextInt();
            if(n % 10 == 0){
                break;
            }
            System.out.println(n);
        }while(true);
    }
}

// continue statement
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        for (int i=0 ; i<=10 ; i++){
            if(i == 5){
                continue;
            }
            System.out.println(i);
        }
    }
}

// display all no except multiple of 10
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n : ");
        do{
            System.out.println("Enter your number : ");
            int n = sc.nextInt();
            if(n % 10 == 0){
                continue;
            }
            System.out.println("your num was : " + n);
        }while(true);
    }
}

// check if num is prime or not
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        Scanner sc = new Scanner(System.in);
        int  n = sc.nextInt();
        if(n == 2){
            System.out.println("no is prime");
        }else{
            boolean isPrime = true;
            for(int i=2 ; i<=n-1 ; i++){
                if(n % i == 0){
                    isPrime = false;
                }
            }
            if(isPrime == true){
                System.out.println("num is prime");
            }else{
                System.out.println("num is not prime");
            }
        }
    }
}

// or
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        Scanner sc = new Scanner(System.in);
        int  n = sc.nextInt();
        if(n == 2){
            System.out.println("no is prime");
        }else{
            boolean isPrime = true;
            for(int i=2 ; i<=Math.sqrt(n) ; i++){ //Math.sqrt() for under root n
                if(n % i == 0){
                    isPrime = false;
                }
            }
            if(isPrime == true){
                System.out.println("num is prime");
            }else{
                System.out.println("num is not prime");
            }
        }
    }
}

//Write a program that reads a set of integers and then prints the sum of the even and odd integers 
import java.util.*;
public class JavaBasics {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n; 
        int num;
        int evenSum = 0;
        int oddSum = 0;

        System.out.println("Enter how many numbers:");
        n = sc.nextInt();
        System.out.println("Enter the numbers:");

        for (int i = 1; i <= n; i++) {
            num = sc.nextInt();
            if (num % 2 == 0) {
                evenSum = evenSum + num;
            }
            else {
                oddSum = oddSum + num;
            }
        }
        System.out.println("Sum of even numbers: " + evenSum);
        System.out.println("Sum of odd numbers: " + oddSum);
    }
}

// print pattern * nested loop
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        for (int i=0 ; i<=4 ; i++){
            for(int j=0 ; j<=i ; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

// print reverse pattern * nested loop
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        int n = 6;
        for (int i=0 ; i<=6 ; i++){
            for(int j=0 ; j<=n-i+1 ; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

// print half num pyramid
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        int n = 7;
        for (int i=0 ; i<=n ; i++){
            for(int j=0 ; j<=i ; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}

// print alphabet pyramid
import java.util.*;
public class JavaBasics{
    public static void main (String args [] ){
        int n = 4;
        char ch = 'a';
        for (int i=1 ; i<=n ; i++){
            for(int j=1 ; j<=i ; j++){
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
    }
}

/************* FUNCTIONS/METHODS *************/
public class JavaBasics{
    public static void printHello(){
        System.out.print("Hello!!!");
    }
    public static void main (String args [] ){
        printHello();
    }
}

// sum a & b
public class JavaBasics{
    public static void calcSum(int num1, int num2){ //parameters or formal parameters
        int sum = num1 + num2;
        return sum;
    }
    public static void main (String args [] ){
        Scanner sc = new Scanner (System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int sum = calcSum(a,b); //arguments or actual arguments
        System.out.println("Sum is : " + sum);
    }
}

// swap
public class JavaBasics{
    public static void swap(int a, int b){
        int temp = a;
        a = b;
        b = temp;
        System.out.print("a = " + a);
        System.out.print("b = " + b);
    }
    public static void main (String args [] ){
        int a = 25;
        int b = 52;
        swap(a,b);
    }
}

// product of a & b
public class JavaBasics{
    public static void multiply(int a, int b){
        int product = a * b;
        return product;
    }
    public static void main (String args [] ){
        int a = 25;
        int b = 52;
        int mul = multiply(a,b);
        System.out.println("a * b = " + mul);
        mul = multiply(45, 54);
        System.out.println("a * b = " + mul);
    }
}

// factorial
public class JavaBasics{
    public static void factorial(int a){
        int f = 1;
        for (int i=1; i<=n ; i++){
            f = f*i;
        }
        return f;
    }
    public static void main (String args [] ){
        System.out.println(factorial(10));
    }
}

// binomial coefficient
public class JavaBasics{
    public static int binCoeff(int n, int r) {
        int fact_n = factorial(n);
        int fact_r = factorial(r);
        int fact_ncr = factorial(n-r);
        int binCoeff = fact_n / (fact_r * fact_ncr);
        return binCoeff;
    }
    public static void main (String args [] ){
        System.out.println(binCoeff(10,5));
    }
}

// function overloading using parameters
public class JavaBasics {

    // Function to calculate sum of 2 numbers
    public static int sum(int a, int b) {
        return a + b;
    }

    // Function to calculate sum of 3 numbers
    public static int sum(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String args[]) {
        System.out.println(sum(3, 5));
        System.out.println(sum(5, 2, 3));
    }
}

// function overloading using datatypes
public class JavaBasics {

    // Function to calculate sum of float numbers
    public static float sum(float a, float b) {
        return a + b;
    }

    public static void main(String args[]) {
        System.out5.println(sum(3, 5));
        System.out.println(sum(3.2f, .9f));
    }
}

// prime or not (optimized)
public class JavaBasics {

    // Function to check prime number
    public static boolean isPrime(int n) {
        if (n == 2) {
            return true;
        }

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String args[]) {
        System.out.println(isPrime(7));
        System.out.println(isPrime(10));
        System.out.println(isPrime(13));
        System.out.println(isPrime(2));
    }
}

// Function to print prime numbers in range
public class JavaBasics {
    public static void primesInRange(int n) {
        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    public static void main(String args[]) {
        primesInRange(30);
    }
}

// bin to dec
public class JavaBasics {
    public static void binToDec(int binNum) {
        int pow = 0;
        int decNum = 0;
        while (binNum > 0) {
            int lastDigit = binNum % 10;
            decNum = decNum + (lastDigit * (int)Math.pow(2, pow));
            pow++;
            binNum = binNum / 10;
        }
        System.out.println("Decimal of " + binNum +" = "+ decNum);
    }

    public static void main(String args[]) {
        binToDec(101);
    }
}

// dec to bin
public class JavaBasics {
    public static void decToBin(int decNum) {
        int pow = 0;
        int binNum = 0;
        while (decNum > 0) {
            int rem = decNum % 2;
            binNum = binNum + (rem * (int)Math.pow(10, pow));
            pow++;
            decNum = decNum / 2;
        }
        System.out.println("Binary of " + decNum +" = " + binNum);
    }

    public static void main(String args[]) {
        decToBin(5);
    }
}

// Write a Java program to check if a number is a palindrome in Java?
import java.util.Scanner;
public class JavaBasics {
    public static void main(String args[]) {
        System.out.println("Please Enter a number : ");
        Scanner sc = new Scanner(System.in);
        int palindrome = sc.nextInt();

        if (isPalindrome(palindrome)) {
            System.out.println("Number = " + palindrome + " is a palindrome");
        }
        else {
            System.out.println("Number = " + palindrome + " is not a palindrome");
        }
    }

    public static boolean isPalindrome(int number) {
        int palindrome = number;
        int reverse = 0;

        while (palindrome != 0) {
            int rem = palindrome % 10;
            reverse = reverse * 10 + rem;
            palindrome = palindrome / 10;
        }

        if (number == reverse) {
            return true;
        }
        return false;
    }
}


/*********** PATTERNS ************/

// print hollow rectangle
import java.util.*;
public class Patterns{
    public static void hollow_rectangle(int n , int m){
        for(int i =1 ; i<=n; i++){
            for(int j=1 ; j<=m ; j++){
                if(i==1 || i==n || j==1 || j==m){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String args []){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n : ");
        int n = sc.nextInt();
        System.out.println("Enter m : ");
        int m = sc.nextInt();
        hollow_rectangle(n,m);
    }
}

// print inverted and rotated half pyramid
import java.util.*;
public class Patterns{
    public static void inverted_rotated_half_pyramid(int n){
        for(int i=1 ; i<=n ; i++){
            for(int j=1 ; j<=n-i ; j++){
                System.out.print(" ");
            }
            for(int k=1 ; k<=i ; k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void main(String args []){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n : ");
        int n = sc.nextInt();
        inverted_rotated_half_pyramid(n);
    }
}

// print inverted half pyramid with numbers
import java.util.*;
public class Patterns{
    public static void inverted_half_pyramid_with_numbers(int n){
        for(int i=1; i<=n ; i++){
            for(int j=1 ; j<=n-i+1 ; j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    public static void main(String args []){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n : ");
        int n = sc.nextInt();
        inverted_half_pyramid_with_numbers(n);
    } 
}

// print floyd's triangle
import java.util.*; 
public class Patterns{
    public static void floyds_triangle(int n){
        int counter = 1;
        for(int i=1 ; i<=n ; i++){ //rows count
            for(int j=1 ; j<=i ; j++){ // counter print
                System.out.print(counter + " ");
                counter++;
            }
            System.out.println();
        }
    }

    public static void main(String args []){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n : ");
        int n = sc.nextInt();
        floyds_triangle(n);
    } 
}

// print 0-1 triangle
import java.util.*;
public class Patterns{
    public static void zero_one_triangle(int n){
        for(int i=1 ; i<=n ; i++){
            for(int j=1 ; j<=i ; j++){
                if((i+j) % 2 == 0){
                    System.out.print("1 ");
                }else{
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String args []){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n : ");
        int n = sc.nextInt();
        zero_one_triangle(n);
    } 
}

// print butterfly pattern
import java.util.*;
public class Patterns{
    public static void butterfly_pattern(int n){
        for(int i=1 ; i<=n ; i++){
            for(int j=1 ; j<=i ; j++){
                System.out.print("*");
            }
            for(int j=1 ; j<=2*(n-i) ; j++){
                System.out.print(" ");
            }
            for(int j=1 ; j<=i ; j++){
                System.out.print("*");
            }
            System.out.println();
        }

        for(int i=n ; i>=1 ; i--){
            for(int j=1 ; j<=i ; j++){
                System.out.print("*");
            }
            for(int j=1 ; j<=2*(n-i) ; j++){
                System.out.print(" ");
            }
            for(int j=1 ; j<=i ; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void main(String args []){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n : ");
        int n = sc.nextInt();
        butterfly_pattern(n);
    } 
}

// print solid rhombus
import java.util.*;
public class Patterns{
    public static void solid_rhombus(int n){
        for(int i=1 ; i<=n ; i++){
            for(int j=1 ; j<=n-i ; j++){
                System.out.print(" ");
            }
            for(int j=1 ; j<=n ; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void main(String args []){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n : ");
        int n = sc.nextInt();
        solid_rhombus(n);
    } 
}

// print hollow rhombus
import java.util.*;
public class Patterns{
    public static void hollow_rhombus(int n){
        for(int i=1 ; i<=n ; i++){
            for(int j=1 ; j<=n-i ; j++){
                System.out.print(" ");
            }
            for(int j=1 ; j<=n ; j++){
                if(i==1 || i==n || j==1 || j==n){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String args []){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n : ");
        int n = sc.nextInt();
        hollow_rhombus(n);
    } 
}

// print diamond pattern
import java.util.*;
public class Patterns{
    public static void diamond_pattern(int n){
        for(int i=1 ; i<=n ; i++){
            for(int j=1 ; j<=n-i ; j++){
                System.out.print(" ");
            }
            for(int j=1 ; j<=2*(i-1) ; j++){
                System.out.print("*");
            }
            System.out.println();
        }

        for(int i=n ; i>=1 ; i--){
            for(int j=1 ; j<=n-i ; j++){
                System.out.print(" ");
            }
            for(int j=1 ; j<=2*(i-1) ; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void main(String args []){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n : ");
        int n = sc.nextInt();
        diamond_pattern(n);
    } 
}