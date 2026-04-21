public class Homework4 {
	public static void main(String[] args) {
		// int a = 1 * 2 / 2 + 3 - 1;
		// int b = a--;
		// boolean c = a % 2 >= 0;
		// boolean d = ! ( c || true );

		// System.out.println(a); // 2
		// System.out.println(b); // 3
		// System.out.println(c); // true
		// System.out.println(d); // false


		/* คำอธิบาย */

		/* บรรทัดที่ 3 */ /* a = 1 * 2 / 2 + 3 - 1 ได้ 3 */

		/* บรรทัดที่ 4 */ /* assign ค่า a == 3 ให้ b แล้วจึงค่อยกำหนดให้ a ลดลงไป 1 */
		// เพราะ a-- คือการ decrement
		// โดยที่ int a = b-- หมายถึง ให้เอาค่า a assign ให้ b ก่อน
			// แล้วจึงค่อยลด a ลงไป 1 (3-1 = 2)โดย update ค่า a ด้วย


		/* บรรทัดที่ 5 */ /* c = 2 % 2 >= เป็นจริง */

		/* บรรทัดที่ 6 */ /* (true || true) ได้ true */
		// แต่พอเจอ ! ซี่งคือนิเสธ จึงกลายเป็น false

/* alternate case 
		int a = 1 * 2 / 2 + 3 - 1;
		int b = a - 1;
		boolean c = a % 2 >= 0;
		boolean d = ! ( c || true );

		System.out.println(a); //
		System.out.println(b); //
		System.out.println(c); //
		System.out.println(d); //

*/
	}
}
