package android.util;

public class Log {

	public static void e(String tag, String message)
	{
		System.out.println("E: " + tag + ":" + message);
	}

	public static void i(String tag, String message) {
		System.out.println("I: " + tag + ":" + message);
	}
}
