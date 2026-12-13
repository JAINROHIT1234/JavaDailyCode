package Day_37_Types_of_Interface;

@FunctionalInterface  //For Understanding Purpose , not necessary
public interface IAccount {
	
	void openAccount(); //Only one abstract Method -SAM(Single abstract Method)
	
	//Other method might be any number of but Abstract is only one 
	
	default void addBeni() {
		
	}

}
