package com.focus.testcases;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


public class SampleCalenderTest {	
	
	public void addingDays(int i)
	{
		LocalDate futureDate = LocalDate.now().plusDays(i);		
	     DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	     String dateStr = futureDate.format(formatter);	     
	     System.out.println("after adding "+i+" days  :"+ dateStr);

	}
	
	public void addingWeeks(int i)
	{
		LocalDate futureDate = LocalDate.now().plusWeeks(i);	
		
		
	     DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	     String dateStr = futureDate.format(formatter);	     
	     System.out.println("after adding "+i+" Weeks  :"+ dateStr);

	}
	
	public void addingMonths(int i)
	{
		LocalDate futureDate = LocalDate.now().plusMonths(i);		
	     DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	     String dateStr = futureDate.format(formatter);	     
	     System.out.println("after adding "+i+" Months  :"+ dateStr);

	}
	
	public void addingYears(int i)
	{
		LocalDate futureDate = LocalDate.now().plusYears(i);		
	     DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	     String dateStr = futureDate.format(formatter);
	     System.out.println("after adding "+i+" Years  :"+ dateStr);
	     

	}
	
	public void minusDays(int i)
	{
		LocalDate futureDate = LocalDate.now().minusDays(i);	
	     DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	     String dateStr = futureDate.format(formatter);
	     System.out.println("after removing "+i+" days  :"+ dateStr);

	}
	
	
	public void minusWeeks(int i)
	{
		LocalDate futureDate = LocalDate.now().minusWeeks(i);	
	     DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	     String dateStr = futureDate.format(formatter);
	     System.out.println("after removing "+i+" weeks  :"+ dateStr);

	}
	
	public void minusMoths(int i)
	{
		LocalDate futureDate = LocalDate.now().minusMonths(i);	
	     DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	     String dateStr = futureDate.format(formatter);
	     System.out.println("after removing "+i+" Months  :"+ dateStr);

	}
	
	public void minusYears(int i)
	{
		LocalDate futureDate = LocalDate.now().minusYears(i);	
	     DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	     String dateStr = futureDate.format(formatter);
	     System.out.println("after removing "+i+" Years  :"+ dateStr);

	}
	

	public static void main(String[] args)
	
	{
		
		SampleCalenderTest s1=new SampleCalenderTest();	
		/*s1.addingDays(10);		
		s1.addingYears(2);
		s1.addingMonths(2);
		s1.minusYears(2);
		s1.minusDays(10);*/
		
		s1.addingWeeks(1);
		
		
		

	}

}
