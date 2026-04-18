// Melissa Joyce  CIS-406  Vacation Diary Part 1  April 17, 2026

package vacationdiary1;

// To import necessary utilities

import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class VacationDiary1 
{

	public static void main(String[] args) 
	{
		// Create the diary header
		
		System.out.println("Vacation Diary\n");
		
		// Activate the Scanner and Create code for the user's input
		
		Scanner input = new Scanner(System.in);
		System.out.print("Enter Date Vacation Started (mm/dd/yyyy): ");
		String vacationStart = input.next();
		LocalDate.parse(vacationStart, DateTimeFormatter.ofPattern("MM/dd/yyyy"));  // to validate the date input format
		System.out.print("Enter City Visited: ");
		String city = input.next();
		System.out.print("Enter Country Visited: ");
		String country = input.next();
		input.nextLine();
		System.out.print("Enter number of days: ");
		int numberOfDays = input.nextInt();
		System.out.print("Enter Mode of Travel (car, airplane, ship, train, bus): ");
		String travelMode = input.next();
		
		// Display the code's output
		
		System.out.println();
		System.out.println("Details of your trip:\n");
		System.out.println("Date: " + vacationStart);
		System.out.println("City: " + city);
		System.out.println("Country: " + country);
		System.out.println("Number of Days: " + numberOfDays);
		System.out.println("Traveled By: " + travelMode);
		System.out.println("Bye!!!");	
		
		// Close the Scanner
		input.close();
				
	}

}
