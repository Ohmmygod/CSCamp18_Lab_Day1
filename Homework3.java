public class Homework3 {
	public static void main(String[] args) {
		String studentID = "123"; // ✅

		String full name = "Tyrannosaurus Rex"
		// ห้ามใช้ Space ต้องตั้งเป็น fullName หรือ full_name
		// ต้องใส่ semicolon (;) ด้วย

		int year = 3; // ✅

		String class = "4/2";
		// ตั้งชื่อตัวแปรว่า class ไม่ได้ เพราะเป็น Reserved Word ใน Java

		Float grade = 3.52;
		// ผิด เพราะว่า การ assign ค่าเป็นทศนิยมอย่าง 3.52
		// Java จะพิจารณาให้เป็น datatype ชนิด 'double'
		// ต้องใส่ f ให้เป็น Float grade = 3.52f
	}
}
