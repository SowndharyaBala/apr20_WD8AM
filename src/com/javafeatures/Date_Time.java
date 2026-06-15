package com.javafeatures;

import java.time.*;
import java.time.format.DateTimeFormatter;

public class Date_Time {

	public static void main(String[] args) {
		
		LocalDate date = LocalDate.now();
		System.out.println(date);
		
		LocalTime time = LocalTime.now();
		System.out.println(time);
		
		LocalDateTime dt = LocalDateTime.now();
		System.out.println(dt);
		
		//custom date and time
		LocalDate myDate = LocalDate.of(2036, 10, 20);
		System.out.println(myDate);
		
		LocalTime myTime = LocalTime.of(23, 10);
		System.out.println(myTime);
		
		//add or subtract
		LocalDate future = LocalDate.now().plusMonths(5);
		System.out.println(future);
		
		LocalDate past = LocalDate.now().minusDays(5);
		System.out.println(past);
		
		//date difference
		LocalDate d1 = LocalDate.now();
		LocalDate d2 = LocalDate.of(2020, 10, 30);
		Period p = Period.between(d2, d1);
		System.out.println(p.getYears() + " " + p.getMonths() + " " + p.getDays());
		
		//Date format
		LocalDateTime d = LocalDateTime.now();
		System.out.println("without formatting" + d);
		
		DateTimeFormatter newDate = DateTimeFormatter.ofPattern("dd/MM/yy HH:mm:ss.SSSSSSSSS");
		String output = d.format(newDate);
		System.out.println(output);
				

	}

}

//dd = date
//MM => month
//yy => year

//HH
//mm
