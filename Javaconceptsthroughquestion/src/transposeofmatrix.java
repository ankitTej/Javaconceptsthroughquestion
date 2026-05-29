
public class transposeofmatrix {

	public static void main(String[] args) {
		int arr[][] = { { 1, 2 }, { 3, 4 }, { 5, 6 } };
		int resultantarr[][] = new int[2][3];
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 2; j++) {

				System.out.print(arr[i][j] + " ");
			}
			System.out.println("");
		}

		for (int i = 0; i < 2; i++) {
			for (int j = 0; j < 3; j++) {

				resultantarr[j][i] = arr[i][j];
				System.out.print(resultantarr[j][i] + " ");
			}
			System.out.println("");
		}

	}

}
