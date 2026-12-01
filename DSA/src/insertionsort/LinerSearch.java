package insertionsort;

public class LinerSearch {
	static int liner(int target, int[]a) {
		for(int i=0;i<a.length;i++) {
			if(a[i]==target) {
				return i;
				
			}
			
		}
		return -1;
		
	}
	public static void main(String[] args) {
		int[]a= {1,2,3,4,5};
		System.out.println(liner(4, a));
		
	}

}
