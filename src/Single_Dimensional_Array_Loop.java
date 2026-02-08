
public class Single_Dimensional_Array_Loop {

	public static void main(String[] args) {
		int StudentID[] = new int[5];
		StudentID[0] = 15173022;
		StudentID[1] = 15123022;
		StudentID[2] = 15123022;
		StudentID[3] = 15343022;
		StudentID[4] = 19873022;
		
		int ArraySize = StudentID.length;
		
		for(int i = 0; i < ArraySize; i++) {
			System.out.println("Student ID is " + StudentID[i]);
		}

	}

}
