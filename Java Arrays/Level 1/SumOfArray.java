import java.util.Scanner;
class SumOfArray{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		double array[] = new double[10];
		double total = 0.0;
		int i=0;
		while(true){
			System.out.print("Enter number" + (i+1) + ": ");
			double n = sc.nextDouble();
			if (array[i]==0 && array[i]<0){
				break;
			}
			else{
				array[i] = n;
			}
			i++;
		}
		for(i=0;i<=array.length;i++){
			total+= array[i];
		}
		System.out.println("The sum of elements of the array is:" + total);
	}
}	
	
			