package com.Tricon.ContactManagement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Store {
    static ArrayList<Phone> arr=new ArrayList<>();
    public static void Add_Contact()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter name: ");
        String name=sc.nextLine();
        System.out.println("Enter type: ");
        String type=sc.nextLine();
        System.out.println("Enter phone number: ");
        double phone_number=sc.nextDouble();
        arr.add(new Phone(name,type,phone_number));
        System.out.println("Contact Added!");
    }
    public static void search_contact()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter name: ");
        String nam=sc.nextLine();
        boolean found=false;
       for(Phone p:arr)
       {
           if(p.name.equalsIgnoreCase(nam))
           {
               System.out.println(p.name+" "+p.phone_number+" "+p.type);
               found=true;
           }
       }
       if(!found)
       {
           System.out.println("Record not found");
       }
    }
    public static void Delete_Contact()
    {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter name: ");
    String delName=sc.nextLine();
        boolean removed = false;
        Iterator<Phone> itr = arr.iterator();
        while (itr.hasNext()) {
            Phone p = itr.next();
            if (p.name.equalsIgnoreCase(delName)) {
                itr.remove();
                removed = true;
            }
        }

        if (removed) {
            System.out.println("Record with name '" + delName + "' deleted successfully.");
        } else {
            System.out.println("No record found for: " + delName);
        }
    }
    public static void display()
    {
        if(arr.isEmpty())
        {
            System.out.println("Phone List is Empty");
        }
        else {
            for(Phone p:arr)
            {
                System.out.println(p.name+": "+p.phone_number+", "+p.type);
            }
        }
    }
}
