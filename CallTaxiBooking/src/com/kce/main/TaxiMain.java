package com.kce.main;

import java.util.Scanner;

import com.kce.service.TaxiService;

public class TaxiMain {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);
	        TaxiService service = new TaxiService(4);
	        while (true) {
	            System.out.println("1.Book Taxi");
	            System.out.println("2.Display Taxi Details");
	            System.out.println("3.Exit");

	            System.out.println("Enter a Choice");
	            int choice = sc.nextInt();

	            switch (choice) {

	                case 1:
	                    System.out.println("Enter CustomerID:");
	                    int customerId = sc.nextInt();

	                    System.out.println("Enter PickupPoint(A-F):");
	                    char pickup = sc.next().charAt(0);

	                    System.out.println("Enter DropPoint(A-F):");
	                    char drop = sc.next().charAt(0);

	                    System.out.println("Enter PickupTime:");
	                    int pickupTime = sc.nextInt();

	                    service.bookTaxi(customerId, pickup, drop, pickupTime);
	                    break;

	                case 2:
	                    service.displayDetails();
	                    break;

	                case 3:
	                    System.exit(0);
	            }
	        }
	    }
	}


