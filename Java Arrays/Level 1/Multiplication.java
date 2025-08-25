import java.util.Scanner;
class Multiplication{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int n = sc.nextInt();
		int number[]= new int[10];
		int i;
		for (i=1;i<=10;i++){
			number[i] = n*i;
			System.out.println(n + " * " + i + " = " + number[i]);
		}
	}
}