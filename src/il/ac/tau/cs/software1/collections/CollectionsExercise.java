package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Comparator;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * 
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> counts = new HashMap<>();

		for (Map<Character, Set<String>> dict : mapsList) {
			for (Character c : dict.keySet()) {
				if (counts.containsKey(c) == false) {
					counts.put(c, new HashMap<>());
				}
				Map<String, Integer> strCounts = counts.get(c);

				for (String s : dict.get(c)) {
					if (strCounts.containsKey(s)) {
						strCounts.put(s, strCounts.get(s) + 1);
					} else {
						strCounts.put(s, 1);
					}
				}
			}
		}

		Map<Character, Integer> result = new HashMap<>();
		for (Character c : counts.keySet()) {
			int max = 0;
			for (Integer count : counts.get(c).values()) {
				if (count > max) {
					max = count;
				}
			}
			result.put(c, max);
		}

		return result;
	}

	/*
	 * @pre: p is a prime number
	 * 
	 * @pre: the numbers in lst are not negative
	 * 
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<>(lst);
		result.sort(new Comparator<Integer>() {
			public int compare(Integer a, Integer b) {
				int cmp = Integer.compare(a % p, b % p);
				if (cmp != 0) {
					return cmp;
				}
				return Integer.compare(lst.indexOf(b), lst.indexOf(a));
			}
		});

		return result;
	}
}
