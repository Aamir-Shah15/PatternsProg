package Bush;

import java.util.Scanner;

public class DaysOfWeek {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter a day between Sunday to Saturday : ");
	String dayName = sc.nextLine();
	
	if (dayName.equals("Sunday")) {
	System.out.println("dayOne");
	} else if (dayName.equals("Monday") ){
		System.out.println("DayTwo");
		
	} else if (dayName.equals("Tuesday")) {
		System.out.println("DayThree");
	} else if (dayName.equals( "Wednesday")) {
		System.out.println("DayFour");
	} else if (dayName.equals( "Thursday")) {
		System.out.println("DayFive");
	} else if (dayName.equals( "Friday")) {
		System.out.println("DaySix");
	} else if (dayName.equals("Saturday")) {
		System.out.println("DaySeven");
	} else {
		System.out.println("Invalid input. Please enter valid day. ");
	}
  
	}

}
