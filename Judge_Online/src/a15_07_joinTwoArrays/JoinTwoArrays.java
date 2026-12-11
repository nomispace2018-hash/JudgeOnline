package a15_07_joinTwoArrays;

public class JoinTwoArrays {
	public static void main(String[] args) {
		double[] array1 = {10.5, 7.4, 20.10, 35.32, 60.67, 9.21, 3.4, 53.6, 17.3, 87.8};
		double[] array2 = {12.6, 4.7, 1.31, 32.54, 60.4, 9.31, 134.0, 55.2, 12.2, 43.6, 3.6};
		
		double[] finalArray = join(array1, array2);
		String resultat = "";
		
		for (int i = 0; i < finalArray.length; i++) {
			if (resultat.isEmpty()) {
				resultat = finalArray[i] + "";
			} else {
				resultat = resultat + ", " + finalArray[i];
			}
		}
		
		System.out.print("[");
		System.out.print(resultat);
		System.out.print("]");
	}
	
	public static double[] join(double[] a, double[] b) {
		double[] finalArray = new double[a.length + b.length]; //sumamos directamente las allargadas
		
		//añadimos todo al array
		for (int y = 0; y < a.length; y++) {
			finalArray[y] = a[y];
		}
		
		for (int r = 0; r < b.length; r++) {
			finalArray[a.length + r] = b[r];
		}
		
		return finalArray;
	}
}
