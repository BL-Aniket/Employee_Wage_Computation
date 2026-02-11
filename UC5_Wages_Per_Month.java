package Day3_Employee_Wage_Computation;

public class UC5_Wages_Per_Month {

	public static void main(String[] args) {
		int working_days = 20;
		
		int wage_per_hour = 20;
		
		int hours_per_day = 8;
		
		int single_day_wage = wage_per_hour * hours_per_day;
		
		int monthly_wage = single_day_wage * working_days;
		
		System.out.println("Monthly Wage of Employee : " + monthly_wage);

	}

}
