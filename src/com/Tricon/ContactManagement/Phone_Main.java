package com.Tricon.ContactManagement;
import java.util.Scanner;
public class Phone_Main {
    private static Scanner sc=new Scanner(System.in);
    public static void main(String[] args)
    {
        int choice;
        do {
            System.out.println("=====PHONE BOOK MENU=====");
            System.out.println("1.Add Contact");
            System.out.println("2.Search Contact");
            System.out.println("3.Delete Contact");
            System.out.println("4.Display All Contacts");
            System.out.println("5.Exit");
            System.out.println("Enter your choice: ");
             choice=sc.nextInt();
            switch(choice)
            {
                case 1:
                    Store.Add_Contact();
                    break;
                case 2:
                    Store.search_contact();
                    break;
                case 3:
                    Store.Delete_Contact();
                    break;
                case 4:
                    Store.display();
                    break;
                case 5:
                    System.out.println("Exit....");
                    break;
                default:
                    System.out.println("Please enter valid choice..");
            }
        }
        while(choice!=5);
    }
}
