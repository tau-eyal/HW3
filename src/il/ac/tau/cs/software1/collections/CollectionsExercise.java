package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		// TODO: implement
		Map<Character, Map<String, Integer>> counter = new HashMap<>();
		Map<Character, Integer> result = new HashMap<>();	

		for (Map<Character, Set<String>> dictionary : mapsList) {
    		for (Character character : dictionary.keySet()) {
				Map<String, Integer> innerMap = counter.get(character);

				if (innerMap == null) {
					innerMap = new HashMap<>();
					counter.put(character, innerMap);
				}
        		for (String string : dictionary.get(character)) {
					int count = innerMap.getOrDefault(string, 0);
					innerMap.put(string, count + 1);
        		}
			}
		}
		for (Character character : counter.keySet()) {
			int max = 0;
			for (Integer count : counter.get(character).values()) {
			if (max < count) {
				max = count;
			}
		result.put(character, max);
		}
	}
	return result;
}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		// TODO: implement
		List<Integer> new_lst = new ArrayList<>(lst);

		Comparator<Integer> comparator = new Comparator<Integer>() {
		@Override
		public int compare(Integer a, Integer b) {
			return Double.compare(Math.cos(a % p), Math.cos(b % p));
		}
	};

	Collections.sort(new_lst, comparator);

	return new_lst;
	}
}
