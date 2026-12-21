package exception;

public class InvalidQuantityException extends Exception{
	
	private String exceptionMsg;

	public InvalidQuantityException(String exceptionMsg) {
		super(exceptionMsg);
		this.exceptionMsg = exceptionMsg;
	}

}