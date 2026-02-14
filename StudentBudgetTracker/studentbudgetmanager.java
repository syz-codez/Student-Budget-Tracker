/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.studentbudgetmanager;
import java.util.Scanner;
/**
 *
 * @author syaza_szoqrgp
 */
public class studentbudgetmanager {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        double budget, fd, rt, itnt, fn, total = 0.0;
        int count = 0, choice;
        
        //Store all data in an array
        double[] food = new double[100];
        double[] rent = new double[100];
        double[] internet = new double[100];
        double[] fun = new double[100];
        
        System.out.print ("Welcome to STUDENT BUDGET MANAGER!");
        System.out.print ("\n Enter your total budget:RM ");
        budget = input.nextDouble();
        while(count < 100){
        System.out.println ("Enter the amount of expenses that you had spent on:");
        System.out.print (" 1. Food:RM ");
        fd = input.nextDouble();
        System.out.print (" 2. Rent:RM ");
        rt = input.nextDouble();
        System.out.print (" 3. Internet:RM ");
        itnt = input.nextDouble();
        System.out.print (" 4. Fun:RM ");
        fn = input.nextDouble();
        
        food[count] = fd;
        rent[count] = rt;
        internet[count] = itnt;
        fun[count] = fn;
        
        count++;
        
        double[] expenses = new double[] {fd, rt, itnt, fn};
        
        total = calculateTotal(expenses);
        printReport(budget, total);
        
        System.out.print ("\nEnter a number or (-1) to stop: ");
        choice = input.nextInt();
        if (choice == -1) break;
    }
    }
        public static double calculateTotal(double[] expenses){
            double sum = 0.0;
            for (int i = 0; i < expenses.length; i++){
            sum += expenses[i];
        }
            return sum;
        }
        
        public static void printReport(double budget, double total){
        if (total > budget){
            System.out.println ("Warning! You are overspending!");
        }
        else if(total < budget){
            double saved = budget - total;
            System.out.printf ("Great job! You saved RM%.2f this month.", saved);
        }
        else{
            System.out.println ("You spend exactly your budget!");
        }
    }
}
