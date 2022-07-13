package me.shivamcode.ecoskillshelper;

public class InvalidFieldException extends Exception {

	private static final long serialVersionUID = 5716250223113004440L;

	public InvalidFieldException(String field) {
		super("Invalid " + field);
	}
}
