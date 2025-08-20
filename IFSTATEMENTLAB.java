/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package projectniavila;
import java.util.Scanner;
import java.time.Clock;

/**
 *
 * @author Student
 */
public class jabaactivity {
 
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         
        Scanner input = new Scanner (System.in);
        
        System.out.println("hello input ur age plspls sige na pls" );
        int age=input.nextInt();
        //number input for age checker
        
        if (age<=13){
        System.out.println("you are a child (bata mo pa)");
        //first condition
        } else if (age >=14 && age <= 19) { 
        System.out.println("you are a teenager (okay malaki na ang baby)");
        //second condition
        } else if ( age >=20) {
        System.out.println("you are an adult (welcome to legality)");
        //third condition
    }     
        System.out.println("\nhello input here ang temp sa gawas plspls sige na pls" );
        int temp=input.nextInt();
        //number input for tempchecker
        
        if (temp<0){
        System.out.println("freezing point(katugnaw)");
        //first condition
        } else if (temp >=0 && temp <= 25) { 
        System.out.println("normal weather (impossible temp sa philippines");
        //second condition
        } else if (temp >25) {
        System.out.println("hot weather (in heat na tau lahat)");
        //third condition           
    }
        System.out.println("\nhello input ur grade pramis di taka kataw an (out of 100 only)" );
        int grade=input.nextInt();
        //number input for grade checker
        
        if (grade>=90){
        System.out.println("excellent (VERY GOOD!!!)");
        //first condition
        } else if (grade <=89 && grade >= 75) { 
        System.out.println("good (KAYA MO YAN!!!)");
        //second condition
        } else if ( age <=74) {
        System.out.println("needs improvement (okay lang yan, basta wala nakaigit sa school)");
        //third condition  
    }     
        System.out.println("\ncalculate tag circle" );
        System.out.println("\ncalculate ko gamit ni: \narea = (pi x r^2)\ncircumference = (2 x pi x r)" );
        System.out.println("\ninput radius plspls" );
        
        double radius=input.nextDouble();
        //number input for area and circumference calculator
        double area = Math.PI * (Math.pow(radius, 2));
        //area calculator
        double circumference = (2 * Math.PI * radius);
        //circumference calculator
        
        System.out.println("this is the area:" + area );
        System.out.println("this is the circumference:" + circumference);
        //answer display
        
        if (radius<=0){
        System.out.println("invalid radius (mali mana bai)");
        //radius condition
    }
        System.out.println("\nfinal event, i guess nako ug odd or even ba imong number" );
        int number = input.nextInt();
        //number input for odd or even identifier
        
        if (number % 2 == 0) {
        //even identifier condition
        System.out.println("the number is even");
        } else {
        System.out.println("the number is odd");
        //odd identifier
      }    
   } 
}
