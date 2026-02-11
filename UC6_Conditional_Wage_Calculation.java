package Day3_Employee_Wage_Computation;

public class UC6_Conditional_Wage_Calculation {

	public static void main(String[] args) {
		int total_working_hours_per_month = 100;
		
		int total_working_days_per_month = 20;
		
		int wage_per_hour = 20;
		
		int hours_per_day = 8;
		
		int totalHours = 0;
		
		int totalWage = 0;
		
		for (int day = 1; day <= total_working_days_per_month && totalHours < total_working_hours_per_month; day++) {
			int hoursWorkedToday = hours_per_day;
			
			if (totalHours + hoursWorkedToday > total_working_hours_per_month) {
				hoursWorkedToday = total_working_hours_per_month - totalHours;
			}
			
			int dailyWage = hoursWorkedToday * wage_per_hour;
			
			totalHours += hoursWorkedToday;
			
			totalWage += dailyWage;
			
			System.out.println("Day " + day + " | Hours Worked : " + hoursWorkedToday + " | Daily Wage : " + dailyWage);
		}
		
		System.out.println("Total Hours : " + totalHours);
		System.out.println("Total Monthly Wage : " + totalWage);
	}

}
