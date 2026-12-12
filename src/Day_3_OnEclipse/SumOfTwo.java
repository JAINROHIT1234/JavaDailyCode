package Day_3_OnEclipse;

class SumOfTwo {
public static void main(String args[]){
int fNo=Integer.parseInt(args[0]);
int sNo=Integer.parseInt(args[1]);

System.out.println("The sum of given numbers are :" +  SumOfTwo.sum(fNo,sNo));

}


static int sum (int a , int b){
	return a+b;
}

}