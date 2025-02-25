package studio.lingye.story.util;

/**
 * 创建人：Marlon Li <br>
 * 创建时间：2010-8-27 <br>
 * 功能描述： 处理数字的Util、计算百分比<br>
 */
public class NumUtil {
	private static final char[] numbersAndLetters = ("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ").toCharArray();

	/**
	 * 转换为自定义进制
	 * @param number
	 * @return
	 */
	public static String customBase(long number) {
		int base = numbersAndLetters.length;
		StringBuilder result = new StringBuilder();

		while (number > 0) {
			long l = number % base;
			number /= base;
			result.insert(0, numbersAndLetters[(int)l]);
		}
		return result.toString();
	}

}