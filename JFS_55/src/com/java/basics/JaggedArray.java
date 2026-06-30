package com.java.basics;

public class JaggedArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i,j;
		int [][]arr=new int[4][];
		
	    arr[0]=new int[3];
	    arr[1]=new int[2];
	    arr[2]=new int[4];
	    arr[3]=new int[5];
	    
	    arr[0][0]=10;
	    arr[0][1]=100;
	    arr[0][2]=67;
	    
	    arr[1][0]=4;
	    arr[1][1]=40;
	    
	    arr[2][0]=10;
	    arr[2][1]=100;
	    arr[2][2]=67;
	    arr[2][3]=19;
	    
	    arr[3][0]=170;
	    arr[3][1]=300;
	    arr[3][2]=7;
	    arr[3][3]=9;
	    arr[3][4]=13;
     System.out.println("The given values are ");
     for(i=0;i<arr.length;i++)
     {
    	 for(j=0;j<arr[i].length;j++)
    	 {
    		 System.out.print(arr[i][j] + " ");
    	 }
    	 System.out.println();
     }



	    


	}

}
