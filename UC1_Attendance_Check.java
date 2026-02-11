package Day3_Employee_Wage_Computation;
import java.util.Random;

public class UC1_Attendance_Check {

	public static void main(String[] args) {
		Random random = new Random();
		
		int isPresent = random.nextInt(2);
		
		if (isPresent == 0) {
			System.out.println("Employee is Present");
		} else {
			System.out.println("Employee is Absent");
		}

	}

}


