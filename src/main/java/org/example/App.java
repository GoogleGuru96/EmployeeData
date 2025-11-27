package org.example;

import org.example.Service.EmpService;
import org.example.exception.ChoiceException;

import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        EmpService ser = new EmpService();
        Scanner scn = new Scanner(System.in);
        while (true) {
            try {
                System.out.println("Enter ur Choice");
                System.out.println("1.Insertion");
                System.out.println("2.Updation");
                System.out.println("3.Deletion");
                System.out.println("4.Fetching");
                System.out.println("5.Caching");
                System.out.println("6.Caching2");
                System.out.println("7.Exit");
                int Ch = scn.nextInt();
                switch (Ch) {
                    case 1: {
                        EmpService.Insertion();
                        break;
                    }
                    case 2: {
                        EmpService.Updation();
                        break;
                    }
                    case 3: {
                        EmpService.Deletion();
                        break;
                    }
                    case 4: {
                        EmpService.Fetching();
                        break;
                    }
                    case 5: {
                        EmpService.Caching();
                        break;
                    }
                    case 6: {
                        EmpService.Cachingtwo();
                        break;
                    }
                    case 7: {
                        System.out.println("Good day");
                        return;
                    }
                    default: {
                        throw new ChoiceException("Choose Between 1 to 7");
                    }
                }
            } catch (ChoiceException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}

