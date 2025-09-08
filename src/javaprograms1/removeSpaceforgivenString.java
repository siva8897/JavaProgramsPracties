package javaprograms1;

public class removeSpaceforgivenString {

	public static void main(String[] args) {

		String name = "well come to java";

		String test = name.replaceAll("\\s", "");

		System.out.println("remove spaces for given string:" + test);

	}

}
