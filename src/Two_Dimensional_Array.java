
public class Two_Dimensional_Array {

	public static void main(String[] args) {
		int StudentID[][] = new int[2][2];
		StudentID[0][0] = 12378923;
		StudentID[0][1] = 17878923;
		StudentID[1][0] = 15678923;
		StudentID[1][1] = 12278923;
		
		int ArraySize = StudentID.length;
		for(int i=0; i<ArraySize; i++) {
			for(int j=0; j<StudentID[i].length; j++) {
				System.out.print("\nStudent ID is: " + StudentID[i][j]);
			}
		}

	}

}
