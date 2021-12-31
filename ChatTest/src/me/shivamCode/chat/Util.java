package me.shivamCode.chat;

import java.awt.Color;

public class Util {

	public static float[] RGBtoHSV(String colorStr) {

		float[] a = new float[3];

		Color.RGBtoHSB(Integer.valueOf(colorStr.substring(0, 2), 16), Integer.valueOf(colorStr.substring(2, 4), 16),
				Integer.valueOf(colorStr.substring(4, 6), 16), a);
		return a;
	}

	public static String hsvToRgb(double h, double s, double v) {

//		float[] a = new float[3];

		int rgb = Color.HSBtoRGB((float) h, (float) s, (float) v);
//		return convertFloatsToDoubles(a);

		int red = (rgb >> 16) & 0xFF;

		int green = (rgb >> 8) & 0xFF;

		int blue = rgb & 0xFF;

		return Integer.toHexString(red) + Integer.toHexString(green) + Integer.toHexString(blue);

	}

//	public static String hsvToRgb(double hue, double saturation, double value) {
//		int h = (int) (hue * 6);
//		double f = hue * 6 - h;
//		double p = value * (1 - saturation);
//		double q = value * (1 - f * saturation);
//		double t = value * (1 - (1 - f) * saturation);
//
//		switch (h) {
//		case 0:
//			return rgbToString(value, t, p);
//		case 1:
//			return rgbToString(q, value, p);
//		case 2:
//			return rgbToString(p, value, t);
//		case 3:
//			return rgbToString(p, q, value);
//		case 4:
//			return rgbToString(t, p, value);
//		case 5:
//			return rgbToString(value, p, q);
//		default:
//			throw new RuntimeException("Something went wrong when converting from HSV to RGB. Input was " + hue + ", "
//					+ saturation + ", " + value);
//		}
//	}

	public static String rgbToString(double r, double g, double b) {
		String rs = Integer.toHexString((int) (r * 256));
		String gs = Integer.toHexString((int) (g * 256));
		String bs = Integer.toHexString((int) (b * 256));
		return rs + gs + bs;
	}

	public static double[] convertFloatsToDoubles(float[] input) {
		if (input == null) {
			return null; // Or throw an exception - your choice
		}
		double[] output = new double[input.length];
		for (int i = 0; i < input.length; i++) {
			output[i] = input[i];
		}
		return output;
	}

	public static String[] dtos(double[] d) {

		String[] s = new String[d.length];

		for (int i = 0; i < s.length; i++) s[i] = String.valueOf(d[i]);

		return s;
	}

}
