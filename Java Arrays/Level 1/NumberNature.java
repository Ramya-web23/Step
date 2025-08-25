import java.util.Scanner;
class NumberNature{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int number[]= new int[5];
		int i;
		for (i=0;i<5;i++){
			System.out.print("Enter number" + (i+1) + ": ");
			number[i] = sc.nextInt();
		}
		for (i=0;i<number.length;i++){
			if ( number[i]>0){
				System.out.print(number[i] + " is postive");
				if(number[i]%2==0){
					System.out.println(" and even");
				}
				else{
					System.out.println(" and odd");
				}
			}
			else if (number[i] < 0){
				System.out.println(number[i] + " is negative");
			}
			else{
				System.out.println("number" + (i+1) +" is zero");
			}
		}
		for(i=0;i<1;i++){
			if (number[0]==number[number.length-1]){
				System.out.println("First number is equal to second number");
			}
			else if (number[0]>number[number.length-1]){
				System.out.println("First number is greater than the second number");
			}
			else if(number[0]<number[number.length-1]){
				System.out.println("First number is lesser than the second number");
			}
			else
				break;
		}
	}
}
				