package pwdvalidation;

import java.util.Scanner;

public class Maindemo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the password ");
		String pass=sc.next();
		Validate d=new Validate();
		if(d.ValidatePass(pass))
		{
			System.out.println("Password is accepted");
		}
		

	}

}
