public class Patterns {
	public static void main(String[] args) {
		// Pattern(9);
	}
}

// Pattern 1
// static void pattern1(int n) {
// for (int row = 1; row <= n; row++) {
// for (int col = 1; col <= n; col++) {
// System.out.print("* ");
// }
// System.out.println();
// }
// }

// Pattern 2
// static void pattern2(int n) {
// for (int row = 1; row <= n; row++) {
// for (int col = 1; col <= row; col++) {
// System.out.print("* ");
// }
// System.out.println();
// }
// }

// Pattern 3
// static void pattern3(int n) {
// for (int row = 1; row <= n; row++) {
// for (int col = n; col >= row; col--) { // col=1;col<=n-row+1;col++
// System.out.print("* ");
// }
// System.out.println();
// }
// }

// Pattern 4
// static void pattern4(int n) {
// for (int row = 1; row <= n; row++) {
// for (int col = 1; col <= row; col++) {
// System.out.print(col + " ");
// }
// System.out.println();
// }
// }

// Pattern 5
// static void pattern5(int n) {
// 	for (int row = 1; row < 2 * n; row++) {
// 		int totalColInRow = row > n ? 2 * n - row : row;
// 		for (int col = 0; col < totalColInRow; col++) {
// 			System.out.print("* ");
// 		}
// 		System.out.println();
// 	}
// }

// Pattern 17
// static void patter(int n) {
// 	for(int row=1;row<= 2 * n;row++){
// 		int c = row > n ? 2 * n - row : row;
// 		for (int Spaces = 0; Spaces < n - c; Spaces++) {
// 			System.out.print("  ");
// 		}
// 		for (int col = c; col >= 1; col--) {
// 			System.out.print(col+" ");
// 		}
// 		for (int col = 2; col <= c; col++) {
// 			System.out.print(col+" ");
// 		}
// 		System.out.println(" ");
// 	}
// }

// Pattern 28
// static void pattern28(int n) {
// 	for (int row = 1; row <= 2 * n; row++) {
// 		int totalColInRow = row > n ? 2 * n - row : row;
// 		int noOfSpaces = n - totalColInRow;
// 		for(int s = 1; s <= noOfSpaces; s++){
// 			System.out.print(" ");
// 		}
// 		for (int col = 1; col <= totalColInRow; col++) {
// 			System.out.print("* ");
// 		}
// 		System.out.println();
// 	}
// }

// Pattern 30
// static void patter30(int n) {
// 	for(int row=1;row<=n;row++){
// 		for (int Spaces = 0; Spaces < n - row; Spaces++) {
// 			System.out.print("  ");
// 		}
// 		for (int col = row; col >= 1; col--) {
// 			System.out.print(col+" ");
// 		}
// 		for (int col = 2; col <= row; col++) {
// 			System.out.print(col+" ");
// 		}
// 		System.out.println(" ");
// 	}
// }

// Pattern 31
/*
 * 		4 4 4 4 4 4 4
 * 		4 3 3 3 3 3 4
 * 		4 3 2 2 2 3 4
 * 		4 3 2 1 2 3 4
 * 		4 3 2 2 2 3 4
 * 		4 3 3 3 3 3 4
 * 		4 4 4 4 4 4 4
 */
// static void Pattern(int n){
// 	n = 2 * n;
// 	for (int row = 1; row < n; row++) {
// 		for (int col = 1; col < n; col++) {
// 			int atEveryIndex = Math.min(Math.min(row,col), Math.min(n-row, n-col));
// 			System.out.print(atEveryIndex+" ");
// 		}
// 		System.out.println();
// 	}
// }
// static void Pattern31(int n){
// 	int OriginalN = n;
// 	n = 2 * n;
// 	for (int row = 1; row < n; row++) {
// 		for (int col = 1; col < n; col++) {
// 			int atEveryIndex = OriginalN - Math.min(Math.min(row,col), Math.min(n-row, n-col));
// 			System.out.print(atEveryIndex+" ");
// 		}
// 		System.out.println();
// 	}
// }