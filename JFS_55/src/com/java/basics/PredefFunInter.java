package com.java.basics;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class PredefFunInter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Predicate<Integer> p=i->i%2==0;
		System.out.println(p.test(45));		
		System.out.println(p.test(89));
		System.out.println(p.test(90));
		
		String[] names= {"prabhas","Anushka","Rana","Satyaraj","Ramya krishna"};
		
		for(String str:names) 
		{
			Predicate<String> p1=s->s.length()>5;
			
			if(p1.test(str))
			{
				System.out.println(str);
			}
		}
		
		// Funtion:input,output--->performance some action produce some result
		
		Function<Integer,Integer> f=k->k*k;
		System.out.println(f.apply(2));
		System.out.println(f.apply(4));
		System.out.println(f.apply(8));
		
		// String----->integer
		
		Function<String,Integer> f1=st->st.length();
		System.out.println(f.apply("prabhas"));
		System.out.println(f.apply("wrongturn"));
		System.out.println(f.apply("deathrace"));
		
		
		
		Consumer<String> c=l->System.out.println(l);
		c.accept("chatting");
		c.accept("watching movies");
		c.accept("last 4 hours");
		
		// supplier---->get objects
		
		Supplier
		


		

	}

}
