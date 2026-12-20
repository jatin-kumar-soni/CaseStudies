package exception;

public class InsufficientStockException extends RuntimeException {
	
	private String exceptionMsg;

	public InsufficientStockException(String exceptionMsg) {
		super(exceptionMsg);
		this.exceptionMsg = exceptionMsg;
	}

}
