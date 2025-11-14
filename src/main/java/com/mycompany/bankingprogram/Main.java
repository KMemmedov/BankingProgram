/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bankingprogram;
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
       
        double balance =0;
        boolean isRunning=true;
        int choice;
       
        while(isRunning){
        System.out.println("*************************");
        System.out.println("Banking Program");
        System.out.println("Choose one of theese options");
        System.out.println("1.Show Balance");
        System.out.println("2.Deposit");
        System.out.println("3.Withdraw");
        System.out.println("4.Exit");
        System.out.println("*************************");
             choice=scanner.nextInt();
       switch(choice){
           case 1-> showBalance(balance);
           case 2->balance+=deposit();
           case 3->balance-=withdraw(balance);
           case 4->isRunning=false;
           default->System.out.print("INVALIDCHOICE");      
       }
        }
        System.out.println("*************************");
        System.out.println("Thank you.Have a nice day!");
        System.out.println("*************************");
 
        scanner.close();
        
       

       
    }
    static void showBalance(Double balance){
         System.out.printf("$%.2f\n", balance);
    }
    static double deposit(){
        double amount;
        System.out.println("Enter an Amount to be Deposited");
        amount=scanner.nextDouble();
        
        
        if(amount<0){
            System.out.println("Amount can't be negative");
            return 0;
        }else{
                    return amount;
        }
        
    }
    static double withdraw(double balance){
        double amount;
        System.out.print("Enter amount to be withdrawn: ");
        amount=scanner.nextDouble();
        if(amount>balance){
            System.out.println("Your balance is not enough");
            return 0 ;
        }else if(amount<0){
            System.out.println("Amount can't be negative");
            return 0;
        }else{
            return amount;
        }
    }
  
    
}
