package studio.lingye.story.util;

import org.apache.commons.lang3.RandomStringUtils;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Random;
import java.util.UUID;

/**
 * 创建人：Marlon Li <br>
 * 创建时间：2010-8-27 <br>
 * 功能描述： 处理数字的Util、计算百分比<br>
 */
public class NumUtil {
	private static Random strGen = new Random();
	private static Random numGen = new Random();
	private static char[] numbersAndLetters = ("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ")
			.toCharArray();
	private static char[] numbers = ("0123456789").toCharArray();

	/** * 产生随机字符串 * */
	public static final String randomString(int length) {
		if (length < 1) {
			return null;
		}
		char[] randBuffer = new char[length];
		for (int i = 0; i < randBuffer.length; i++) {
			randBuffer[i] = numbersAndLetters[strGen.nextInt(61)];
		}
		return new String(randBuffer);
	}

	/** * 产生随机数值字符串 * */
	public static final String randomNumStr(int length) {
		if (length < 1) {
			return null;
		}
		char[] randBuffer = new char[length];
		for (int i = 0; i < randBuffer.length; i++) {
			randBuffer[i] = numbers[numGen.nextInt(9)];
		}
		return new String(randBuffer);
	}

	private static int DEKHash(String str) {
		int hash = str.length();

		for (int i = 0; i < str.length(); i++) {
			hash = ((hash << 5) ^ (hash >> 27)) ^ str.charAt(i);
		}

		return (hash & 0x7FFFFFFF);
	}

	/** * 产生随机字符串2 * */
	public static String createId(int nlen) {
		String id = UUID.randomUUID().toString();

		id = DEKHash(id) + "";

		int diff = nlen - id.length();
		String randStr = RandomStringUtils.randomAlphabetic(nlen);
		for (int i = 0; i < diff; i++) {
			int randIndex = (int) (Math.random() * randStr.length());
			int index = (int) (Math.random() * id.length());
			id = id.substring(0, index) + randStr.charAt(randIndex) + id.substring(index, id.length());
		}
		return id;
	}

	/**
	 * 转换为BigDecimal
	 * 
	 * @param o
	 * @return BigDecimal
	 * @author fantasy
	 * @date 2013-8-27
	 */
	public static BigDecimal toBig(Object o) {
		if (o == null || o.toString().equals("") || o.toString().equals("NaN")) {
			return new BigDecimal(0);
		}
		return new BigDecimal(o.toString());
	}

	/**
	 * 计算百分比
	 * 
	 * @param divisor
	 * @param dividend
	 * @return String
	 * @author fantasy
	 * @date 2013-8-27
	 */
	public static String getPercent(Object divisor, Object dividend) {
		if (divisor == null || dividend == null) {
			return "";
		}
		NumberFormat percent = NumberFormat.getPercentInstance();
		// 建立百分比格式化引用
		percent.setMaximumFractionDigits(2);
		BigDecimal a = toBig(divisor);
		BigDecimal b = toBig(dividend);
		if (a.equals(toBig(0)) || b.equals(toBig(0)) || a.equals(toBig(0.0)) || b.equals(toBig(0.0))) {
			return "0.00%";
		}
		BigDecimal c = a.divide(b, 4, BigDecimal.ROUND_DOWN);
		return percent.format(c);
	}

	/**
	 * 计算比例
	 * 
	 * @param divisor
	 * @param dividend
	 * @return String
	 * @author fantasy
	 * @date 2013-10-9
	 */
	public static String divideNumber(Object divisor, Object dividend) {
		if (divisor == null || dividend == null) {
			return "";
		}
		BigDecimal a = toBig(divisor);
		BigDecimal b = toBig(dividend);
		if (a.equals(toBig(0)) || b.equals(toBig(0))) {
			return "0";
		}
		BigDecimal c = a.divide(b, 2, BigDecimal.ROUND_DOWN);
		return c.toString();
	}

	/**
	 * 去两个数的平均值，四舍五入
	 * 
	 * @param divisor
	 * @param dividend
	 * @return int
	 * @author fantasy
	 * @date 2013-11-6
	 */
	public static int averageNumber(Object divisor, Object dividend) {
		if (divisor == null || dividend == null) {
			return 0;
		}
		BigDecimal a = toBig(divisor);
		BigDecimal b = toBig(dividend);
		if (a.equals(toBig(0)) || b.equals(toBig(0))) {
			return 0;
		}
		BigDecimal c = a.divide(b, 0, BigDecimal.ROUND_HALF_UP);
		return c.intValue();
	}
}