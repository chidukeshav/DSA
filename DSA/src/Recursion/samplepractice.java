package Recursion;

public class samplepractice {
//	static void sum(int no) {
//		if(no==0) {
//			return;
//		}
//		sum(no-1);
//		System.out.println(no);
//		
//	}
//	static void sum(int no) {
//		if(no==0) {
//			return;
//		}
//		System.out.println(no);
//		sum(no-1);
//		
//	}
//	static void sum(int no) {
//		if(no==0) {
//			return;
//		}
//		if(no%2!=0) {
//			System.out.println(no);
//			
//		}
//		sum(no-1);
//		
//	}
	static int sum(int no) {
		if(no==0) {
			return 0;
		}
		return no+sum(no-1);
	}
	public static void main(String[] args) {
		System.out.println(sum(6));
	}

}
