package com.sakshi_14Nov2DAarray;

import java.util.Scanner;

public class Arr1 {

    public static void main(String[] args) {
        int a[][] = new int[3][3];
        int b[][] = new int[3][3];
        int c[][] = new int[3][3];

        System.out.println(a.length);

        Arr1 a1 = new Arr1();
        a1.acceptData(a);
        a1.acceptData(b);

        a1.showData(a);
        a1.showData(b);

        a1.addArray(a, b, c);
        a1.showData(c);
        
        a1.subArr(a, b, c);
        a1.showData(c);
       
        a1.mulArr(a, b, c);
        a1.showData(c);
        
        int n = 3;
        
        a1.searchArr(c, n);
        a1.showData(c);
    }

    public void addArray(int x[][], int y[][], int z[][]) {
        for (int k = 0; k < 3; k++) {
            for (int j = 0; j < 3; j++) {
                z[k][j] = x[k][j] + y[k][j];
            }
        }
    }
    
    public void searchArr(int x[][],int n) {
    	
    	for(int i=0;i<3;i++)
    	{
    		for(int j=0;j<3;j++) {
    			if(x[i][j] == 3) {
    				System.out.println("Element found");
    				break;
    			}
    		}
    	}
    }
    
    public void subArr(int x[][] , int y[][] , int z[][]) {
    	for(int i = 0;i<3;i++) {
    		for(int j=0;j<3;j++) {
    			z[i][j] = x[i][j] - y[i][j];
    		}
    	}
    }

    public void mulArr(int x[][] , int y [][] , int z [][]) {
    	for(int i =0;i<3;i++) {
    		for(int j=0;j<3;j++) {
    			z[i][j] = x[i][j] * y[i][j];
    		}
    	}
    }
    public void showData(int y[][]) {
        System.out.println("Value FRom Array -: ");
        for (int k = 0; k < y.length; k++) {
            for (int j = 0; j < y[k].length; j++) {
                System.out.print(y[k][j] + " ");
            }
            System.out.println();
        }
    }

    public void acceptData(int y[][]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Value -: ");
        for (int k = 0; k < y.length; k++) {
            for (int j = 0; j < y[k].length; j++) {
                y[k][j] = sc.nextInt();
            }
        }
    }
}