package exception;

public class OrderNotFoundException extends Exception {
	String msg;
	public OrderNotFoundException(String msg)
	{
		super(msg);
		this.msg=msg;
	}

}
