package Day_25_final_keyword;

final class Rajesh { // This class does not extend by any other class or do not become parent class
	 final int GST = 8; // constant variable that can not be changed anywhere and this should be in capital case

	 public void habits() { // This method can not be override by any method or changed any thing of this method
					
//		GST=18; // here we try to change final  gst variable which is now constant we can not able to change it we only can use it
		System.out.println("He do not take enough protein");
		System.out.println(GST);
	}

}

class Rohit extends Rajesh { //error because be try to extend final class

	@Override
	public void habits() {  // error because we try to override final method 
		System.out.println("But his son take enough protein");
	};

}