package insertionsort;

import java.util.Arrays;

public class Insertion {
	public static void main(String[] args) {
		int[]a= {3,4,6,2,1,5};
		for(int i=0;i<a.length;i++) {
			int key=a[i];
			int j=i-1;
			while(j>=0&&a[j]>key) {
				a[j+1]=a[j];
				j--;
				
			}
			a[j+1]=key;
		}
		System.out.println(Arrays.toString(a));
	}

}
