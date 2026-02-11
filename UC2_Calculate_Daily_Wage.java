package Day3_Employee_Wage_Computation;

class UC3_Part_Time_Wage {
	void Display_Part_Time_Wage (int wage_per_hour) {
		int part_time_hours = 8;
		
		int calculated_part_time_wage = part_time_hours * wage_per_hour;
		
		System.out.println("Part time Wage of the Employee is : " + calculated_part_time_wage);
	}
	
}

public class UC2_Calculate_Daily_Wage {

	public static void main(String[] args) {
		int wage_per_hour = 20;
		
		int hours_per_day = 8;
		
		int daily_wage = wage_per_hour * hours_per_day;
		
		System.out.println("Daily Wage of the Employee : " + daily_wage);
		
	    UC3_Part_Time_Wage part_time = new UC3_Part_Time_Wage();
	    
	    part_time.Display_Part_Time_Wage(wage_per_hour);
	    
	}

}
