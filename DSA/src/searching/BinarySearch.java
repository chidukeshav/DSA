package searching;

public class BinarySearch {
	static void binarysearch(int[]a,int v) {
		int li=0,hi=a.length-1;
		while(li<hi) {
			int mid=(li+hi)/2;
			if(a[mid]==v) {
				System.out.println("the value is found at "+mid);
				return;
			}
			else if(a[mid]<v) {
				li=mid+1;
			}else {
				hi=mid-1;
			}
		}
		System.out.println("value is not found");
	}
	public static void main(String[] args) {
		
		
		int[]a= {1,2,3,4,5,6,7,8,9};
		binarysearch(a, 5);
		
	}

}
