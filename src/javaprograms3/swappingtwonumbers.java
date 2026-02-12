package javaprograms3;

public class swappingtwonumbers {

	public static void main(String[] args) {

		int a = 10;

		int b = 20;

		System.out.println("befor swapping:" + a + " " + b);

		a = a + b;

		a = a - b;

		a = b - a;

		System.out.println("after swapping:" + a + " " + b);

	}

}
