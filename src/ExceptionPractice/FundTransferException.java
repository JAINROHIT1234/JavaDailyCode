package ExceptionPractice;

public class FundTransferException extends RuntimeException{

	public FundTransferException(String msg){
		super(msg);
	}
	
}
