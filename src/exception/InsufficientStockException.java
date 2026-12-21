package exception;

public class InsufficientStockException extends Exception {
	
	private String exceptionMsg;

	public InsufficientStockException(String exceptionMsg) {
		super(exceptionMsg);
		this.exceptionMsg = exceptionMsg;
	}

}
