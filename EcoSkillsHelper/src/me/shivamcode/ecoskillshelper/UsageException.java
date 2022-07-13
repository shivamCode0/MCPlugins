package me.shivamcode.ecoskillshelper;

public class UsageException extends Exception {

	private static final long serialVersionUID = 8867206677945993959L;

	public UsageException() {
		super("Incorrect command usage");
	}
}
