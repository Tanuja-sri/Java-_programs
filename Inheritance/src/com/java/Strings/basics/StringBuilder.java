
package com.java.Strings.basics;

	public class StringBuilder {

		public static void main(String[] args) {
				
				StringBuilder str = new StringBuilder("Education"); 
				StringBuilder str1= new StringBuilder("education"); // 32 ---> E value compared to normal value and difference is printed

				// StringBuffer str = new StringBuffer(10); ---> capacity becomes 10
				
				System.out.println(str.length());
				System.out.println(str.capacity());
				
				System.out.println(str1.compareTo(str));

				str.append("ComputerComputeru"); 
				// capacity is 16 , if capacity crossed it gets doubled
				
				
				
				// str.append("ComputerComputertanu") ----->capacity will be 34 only , 16|16|16...
				System.out.println(str.length());
				System.out.println(str.capacity());
				
				str.trimToSize();
				System.out.println("after trimming "+str.length());
				System.out.println("after trimming "+str.capacity());
				
				str.setLength(18);
				System.out.println(str);
				
				System.out.println(str.capacity());
				
				System.out.println(str.substring(3,7));
				
				System.out.println(str.delete(5,11)); // ending index position is excluded 
				
				



				

			

			}

		}


	}

}
