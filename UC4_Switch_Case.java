package Day3_Employee_Wage_Computation;
import java.util.Random;

public class UC4_Switch_Case {

	public static void main(String[] args) {
		Random random_num = new Random();
		
		int isPresent = random_num.nextInt(2);
		
		System.out.println(isPresent);
		
		switch (isPresent) {
		    case 0 : 
		    	System.out.println("Employee is Absent");
		    	break;
			
		    case 1 : 
		    	System.out.println("Employee is Present");
		    	break;
		    	
		}

	}

}
