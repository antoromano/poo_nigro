package poo.esempi;

import java.util.Scanner;

public class ProvaTc {

	private static int ciao;

	public static int InserisciN() throws NumNull, NumMin {
		boolean flag = false;
		Scanner sc = new Scanner(System.in);
		c: while (!flag) {
			try {
				System.out.print("Inserisci un numero : ");
				ciao = sc.nextInt();
				if (ciao < 0) {
					throw new NumMin();
				}
				if (ciao == 0) {
					throw new NumNull();
				}
				if (ciao >= 0)
					flag = true;
			} catch (NumNull e) {
				System.out.println("Numero nullo.\n Riprovare...");
				continue c;
			} catch (NumMin ee) {
				System.out.println("Numero minore di zero.\n Riprovare...");
				continue c;
			}
		}
		sc.close();
		return ciao;
	}

	/*
	 * public static <T extends Object> String regex() { Scanner sc = new
	 * Scanner(System.in); while(true) { try{
	 * System.out.print("Inserisci una Stringa :  "); String stringa = sc.next();
	 * if(stringa.equals("[0-9]{-2E9,2E9}")) { return stringa; }
	 * if(stringa.equals()) }
	 * 
	 * } }
	 */
	public static void main(String... args) throws NumMin, NumNull {

		String s = "ciao";
	}
}

class NumMin extends Exception {

	NumMin() {
		super();
	}
}

class NumNull extends Exception {

	NumNull() {
		super();
	}
}
