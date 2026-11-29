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
	static void sum(int no) {
		if(no==0) {
			return;
		}
		sum(no-1);
		System.out.println(no);
	}
	public static void main(String[] args) {
		sum(5);
	}

}
