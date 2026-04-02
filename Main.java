package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //Q1
//        System.out.println("Enter two number to preform { sum (addition), multiply, subtract, divide and remainder} ");
//        System.out.println("Input first number: ");
//        double number1 = input.nextDouble();
//        System.out.println("Input second number: ");
//        double number2= input.nextDouble();
//        System.out.println(number1+"+"+number2+"="+(number1+number2));
//        System.out.println(number1+"-"+number2+"="+(number1-number2));
//        System.out.println(number1+"*"+number2+"="+(number1*number2));
//        System.out.println(number1+"/"+number2+"="+(number1/number2));
//        System.out.println(number1+" mod "+number2+"="+(number1%number2));
        //Q2
//        System.out.println("Enter a number to prints its multiplication table up to 10");
//        System.out.println("Input a number: ");
//        int number = input.nextInt();
//        for (int i = 1; i <=10 ; i++) {
//            System.out.println(number+" x "+i+" = "+(number*i));
//
//        }
        //Q3
//        System.out.println("Area and perimeter of a circle");
//        System.out.println("Enter the radius: ");
//        double r=input.nextDouble();
//        System.out.println("Perimeter is "+(2*Math.PI*r));
//        System.out.println("Area is "+(Math.PI*(Math.pow(r,2))));
        //Q4
//        System.out.println("Enter the count of numbers:");
//        int i =input.nextInt();
//        double sum =0;
//        for (int j = 0; j < i; j++) {
//            System.out.println("Enter an integer: ");
//            sum+=input.nextInt();
//        }
//        System.out.println("The average is: "+(sum/i));
        //Q5
//        System.out.println("Input the first number :");
//        int number1= input.nextInt();
//        System.out.println("Input the second number :");
//        int number2= input.nextInt();
//        System.out.println("Input the third number :");
//        int number3= input.nextInt();
//        System.out.println("The result is: "+((number2+number1)==number3));
//
        //Q6
//        System.out.println("Input a word:");
//        String word =input.nextLine();
//        String result="";
//        for (int i = word.length()-1; i >=0; i--) {
//            result+=word.charAt(i);
//        }
//        System.out.println("Reverse word: "+result);
        //Q7
//        System.out.println("Enter a number: ");
//        double number= input.nextDouble();
//        System.out.println("The number is "+((number%2==0)?"Even":"Odd"));
        //Q8
//        System.out.println("Enter temperature in Centigrade:");
//        double number= input.nextDouble();;
//        System.out.println("Enter temperature in Centigrade:"+((number*1.8)+32));
        //Q9
//        System.out.println("Input a string: ");
//        String word = input.nextLine();
//        System.out.println("Input a number: ");
//        int i = input.nextInt();
//        System.out.println("The character is "+word.charAt(i));
        //Q10
//        System.out.println("Width = ");
//        double Width =input.nextDouble();
//        System.out.println("Height = ");
//        double Height =input.nextDouble();
//        System.out.println("Area is "+Width+" * "+Height+" = "+(Width*Height));
//        System.out.println("Perimeter is 2 * ("+Width+" + "+Height+") = "+(2*(Width+Height)));
        //Q11
//        System.out.println("Input first integer: ");
//        int number1= input.nextInt();
//        System.out.println("Input second integer: ");
//        int number2= input.nextInt();
//        if (number1!=number2){
//        System.out.println(number1+" != "+number2);}
//        if (number1<number2){
//        System.out.println(number1+" < "+number2);}
//        if (number1<=number2){
//        System.out.println(number1+" <= "+number2);}
        //Q12
//        System.out.println("Input seconds: ");
//        double seconds = input.nextDouble();
//        int hours= (int)seconds/3600;
//        int minutes=(int)((seconds/3600-((int)(seconds/3600)))*60);
//        int seconds2 = (int)seconds%60;
//        System.out.println(hours+":"+minutes+":"+seconds2);
        //Q13
//        System.out.println("Input first number: ");
//        int num1=input.nextInt();
//        System.out.println("Input second number: ");
//        int num2=input.nextInt();
//        System.out.println("Input third number: ");
//        int num3=input.nextInt();
//        System.out.println("Input fourth number: ");
//        int num4=input.nextInt();
//        if (num1==num2&&num3==num4&&num4==num1){
//            System.out.println("Numbers are equal! ");
//
//        }else System.out.println("Numbers are not equal! ");
        //Q14
//        System.out.println("Input a number: ");
//        int number = input.nextInt();
//        if (number>0){
//            System.out.println("Number is positive");
//    }else if (number<0){
//            System.out.println("Number is negative");
//        }else System.out.println("Number is zero");
        //Q15
//        System.out.println("Enter numbers ether negatives or positives or zeros to count them (To stop enter -1): ");
//        int number= input.nextInt();
//        int countP=0;
//        int countN=0;
//        int count0=0;
//
//
//        do{
//            if (number>0) {
//                countP++;
//            }else if(number<0){
//                countN++;
//            }else count0++;
//            number= input.nextInt();
//        }while (number!=-1);
//
//        System.out.println(countP+" positives\n"+countN+" negatives\n"+count0+" zeros");
        //Q16 //(can not use mod because the number of digits is not pre-defind  )
//        System.out.println("input an integer: ");
//        String number =Integer.toString(input.nextInt());
//        String result="";
//        for (int i = number.length()-1; i >=0; i--) {
//            result += number.charAt(i);
//        }
//        System.out.println("Output: "+ result);
        //Q17
//        System.out.println("Enter numbers to determine the maximum and minimum (To stop enter 0): ");
//        int number= input.nextInt();
//        int max=number;
//        int min=number;
//
//        while (number!=0){
//            if (number>max) {
//                max=number;
//            }else if(number<min){
//                min=number;
//            }
//            number= input.nextInt();
//        }
//        System.out.println("the large number :"+max);
//        System.out.println("the small number : "+min);
        //Q18
//        System.out.println("Enter String: ");
//        String word= input.nextLine();
//        int count=0;
//        for (int i = 0; i < word.length()-1; i++) {
//            if (word.charAt(i)=='a'||word.charAt(i)=='A'){
//                count++;
//            }
//        }
//        System.out.println("Number of a's: "+count);
    }
}