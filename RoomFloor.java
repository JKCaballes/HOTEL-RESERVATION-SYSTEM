package e;
import java.util.*;

public class RoomFloor {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner x = new Scanner(System.in);
		
		int struct[][] = new int[7][5];
		int input;
		
		do {
			System.out.println("=== HOTEL RESERVATION SYSTEM ===");
			System.out.println("1. View Rooms");
			System.out.println("2. Check In");
			System.out.println("3. Check Out");
			System.out.println("4. Exit");
			System.out.println("Process To: ");
			input = x.nextInt();
			
		switch(input) {
		case 1:
			System.out.println("\nRoom Status:");
			for (int i = 6; i >= 0; i--) {
			System.out.print("Floor " + (i + 1) + ": ");
			for (int j = 0; j < 5; j++) {
			System.out.print("[" + struct[i][j] + "]");
			}
			System.out.println();
			}
			break;
			
		case 2:
			System.out.print("Enter floor (1-7): ");
			int f = x.nextInt() - 1;

			System.out.print("Enter room (1-5): ");
			int r = x.nextInt() - 1;

			if (struct[f][r] == 0) {
				struct[f][r] = 1;
			System.out.println("Check-in successful!");
			} else {
			System.out.println("Room already occupied!");
			}
			break;
		case 3:{
			System.out.print("Enter floor (1-7): ");
			int n = x.nextInt() - 1;

			System.out.print("Enter room (1-5): ");
			int m = x.nextInt() - 1;

			if (struct[m][n] == 1) {
				struct[n][m] = 0;
			System.out.println("Check-out successful!");
			} else {
			System.out.println("Room already empty!");
			}
			}
			break;
			
		case 4:
			 System.out.println("Exiting system...");
			 break;

			 default:
			 System.out.println("Invalid choice!");
			
				
			
			}
		
		
		}while(input!=4);
		
		

	}

}
