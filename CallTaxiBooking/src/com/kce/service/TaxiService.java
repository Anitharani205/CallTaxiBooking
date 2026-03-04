package com.kce.service;

import java.util.ArrayList;
import java.util.List;

import com.kce.bean.Booking;
import com.kce.bean.Taxi;

public class TaxiService {
	public List<Taxi> taxis = new ArrayList<>();
	public TaxiService(int taxiCount)
	{
		for(int i=1;i<=taxiCount;i++)
		{
			taxis.add(new Taxi(i));
		}
	}
	
	public void bookTaxi(int customerId,char pickUp,char drop,int pickupTime)
	{
		Taxi allocatedTaxi=null;
		int minDistance=Integer.MAX_VALUE;
		for(Taxi taxi:taxis)
		{
			if(taxi.getFreeTime()<=pickupTime)
			{
				int distance=taxi.getCurrentLocation()-pickUp;
				if(distance < minDistance)
				{
					allocatedTaxi=taxi;
					minDistance=distance;
				}
				else if(distance==minDistance)
				{
						if(taxi.getTotalEarnings() < allocatedTaxi.getTotalEarnings())
						{
							allocatedTaxi=taxi;
						}
					}
				}
				
				
			}
		if(allocatedTaxi==null)
		{
			System.out.println("Booking Rejection");
			return;
		}
		int distance=Math.abs(pickUp-drop)*15;
		int amount=calculateFare(distance);
		int travelTime=Math.abs(drop-pickUp);
		int dropTime = pickupTime + travelTime;
		
		
		Booking booking = new Booking(customerId,pickUp,drop,pickupTime,dropTime,amount);
		allocatedTaxi.addBooking(booking);
		allocatedTaxi.setCurrentLocation(drop);
		allocatedTaxi.setFreeTime(dropTime);
		allocatedTaxi.addEarning(amount);
		
		System.out.println(allocatedTaxi.getTaxiId() + "is booked");
	}
		private int calculateFare(int distance)
		{
			if(distance <= 5)
			{
				return 100;
			}
			else
			{
				return 100 + (distance-5)*10;
			}
		}
		
		public void displayDetails() {
			for(Taxi taxi:taxis)
			{
				System.out.println("TaxiId" + taxi.getTaxiId() + "TotalEarnings" + taxi.getTotalEarnings());
				
				
				System.out.println("Booking Id  CustomerId  PickUp  Drop  pickupTime  dropTime amount");
				for(Booking b : taxi.getBookings())
				{
					System.out.println(b.getBookingId() + " "+ b.getCustomerId()+" "+ b.getFrom() + " " + b.getTo() +" "+
				b.getPickupTime()+" "+b.getDropTime()+" "+b.getAmount());
				}
				System.out.println();
			}
			
		}
		
		
	}


