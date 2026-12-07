package leet;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class TwoSum {
	static void loops(int[] a, int t) {
		for (int i = 0; i < a.length; i++) {
			for (int j = i + 1; j < a.length; j++) {
				if (a[i] + a[j] == t) {
					System.out.println(a[i] + " " + a[j]);
				}
			}
		}
	}

	public static void main(String[] args) {
		int[] a = { 2, 3, 4, 5, 6, 7, 8, 9 };
//	loops(a,10);
//	hash_set(a,10);
	hash_map(a,10);
//		two(a, 10);
	}

	static void two(int[] a, int t) {
		Arrays.sort(a);
		int i = 0, j = a.length - 1;
		while (i < j) {
			int sum = a[i] + a[j];
			if (sum == t) {
				System.out.println(a[i] + " " + a[j]);
				i++;
				j--;
			} else if (sum < t) {
				i++;
			} else {
				j--;
			}
		}

	}

	static void hash_map(int[] a, int t) {
		Map<Integer, Integer> hm = new HashMap<>();
		for (int i = 0; i < a.length; i++) {
			int com = t - a[i];
			if (hm.containsKey(com)) {
				System.out.println("Values " + a[i] + " " + com);
				//System.out.println("Index  " + i + " " + hm.get(com) + "\n");
			}
			hm.put(a[i], i);
		}

	}

	static void hash_set(int[] a, int t) {
		HashSet<Integer> h = new HashSet<>();
		for (int i = 0; i < a.length; i++) {
			int com = t - a[i];
			if (h.contains(com)) {
				System.out.println(a[i] + " " + com);
			}
			h.add(a[i]);
		}
	}
}
