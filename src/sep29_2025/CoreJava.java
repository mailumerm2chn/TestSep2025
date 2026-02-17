package sep29_2025;

public class CoreJava {

	public static void main(String[] args) {

		String s = "hello";
		String s1 = "he" + "llo";
		if (s == s1) {
			System.out.println(true);
		} else {
			System.out.println(false);
		}

		System.out.println(callMe());
	}

	private static int callMe() {
		try {
			return 1;
		} finally {
			return 2;
		}
	}

}
