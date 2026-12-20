package exception;

public class ProductNotFoundException extends RuntimeException 
{
	private String exceptionMsg;

	public ProductNotFoundException(String exceptionMsg) {
		super(exceptionMsg);
		this.exceptionMsg = exceptionMsg;
	}
	
}
