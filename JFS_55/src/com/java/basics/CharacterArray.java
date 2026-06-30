package com.java.basics;

import java.util.Scanner;

public class CharacterArray {

	public static void main(String[] args) {
		char ch[] = new char[5];
		Scanner sc = new Scanner(System.in);
		for(char i=0;i<ch.length;i++) {
			ch[i] = sc.next().charAt(0);
		}
		System.out.println("vowels");
		for(int i=0;i<ch.length;i++)
		{
			if(ch[i]=='a' || ch[i]=='e' || ch[i]=='i' || ch[i]=='o'|| ch[i]=='u' || ch[i]=='A' || ch[i]=='E' || ch[i]=='I' || ch[i]=='O' || ch[i]=='U')
			{
				System.out.println(ch[i]+ " ");
			}

		}
	}

}
