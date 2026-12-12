package org.ObjectDependency;
import java.util.Scanner;

import org.springframework.context.support.ClassPathXmlApplicationContext; 
public class Q5LoanAppMain {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("Q5LoanAppObj.xml");
		Q5LoanApplication l = (Q5LoanApplication)context.getBean("l");
		
		Scanner xyz = new Scanner(System.in);
		System.out.println("Enter loan amount");
		int amt = xyz.nextInt();
		l.ldisplay(amt);
	}
}
