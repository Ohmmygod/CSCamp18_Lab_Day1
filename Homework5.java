import java.util.Scanner;
public class Homework5 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Hello customer! What is your name?: ");
		String customerName = sc.nextLine();

		System.out.printf("Nice to meet you %s!%n", customerName);
		
		System.out.print("How many berry would you like to buy?: ");
		int berry = sc.nextInt();

		double totalPrice = berry * 2.75;
		System.out.printf("Your total is (%d x 2.75) = %.2f Baht.%n", berry, totalPrice);

		sc.close(); // ต้อง sc.close() เพื่อป้องกันการใช้ resource ใน OS เกิน
	}
}
