/*
 Write a Java program to print the following pattern exactly:

        1
      1 2 1
    1 2 3 2 1
  1 2 3 4 3 2 1
1 2 3 4 5 4 3 2 1

*/
public class JAVA_TEST_0002 {
	public static void main(String[] args) {
		printPalindromePyramid(5);
	}

	
	public static void printPalindromePyramid(int rows) {
		StringBuilder sb = new StringBuilder();

		for (int i = 1; i <= rows; i++) {
			for (int j = 1; j <= rows - i; j++) {
				sb.append("  "); 
			}

			for (int j = 1; j <= i; j++) {
				sb.append(j).append(" ");
			}

			for (int j = i - 1; j >= 1; j--) {
				sb.append(j).append(" ");
			}

			sb.append("\n");
		}

		System.out.print(sb.toString());
	}
}
