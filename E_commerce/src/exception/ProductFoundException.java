package exception;

public class ProductFoundException extends RuntimeException {
	private String exceptionMsg;

	public ProductFoundException(String exceptionMsg) {
		super();
		this.exceptionMsg = exceptionMsg;
	}
	
	
}
