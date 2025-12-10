package com.demo;

import java.util.Scanner;

public class TestTwo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int in=sc.nextInt();
		
		for(int i=1;i<=in;i++)
		{
			if(i%2!=0)
			{
				for(int j=1;j<=i;j++)
				{
					System.out.print(j+" ");
					if(j<i)
					{
						System.out.print("# ");
					}
				}
			}
			else
			{
				for(int j=i;j>=1;j--)
				{
					System.out.print(j+" ");
					if(j>1)
					{
						System.out.print("# ");
					}
				}
			}
			System.out.println();
		}
	}

}
