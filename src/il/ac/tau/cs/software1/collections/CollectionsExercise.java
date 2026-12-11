package il.ac.tau.cs.software1.collections;
import java.util.ArrayList;
import java.util.Collection;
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
		Map<Character, Map<String, Integer>> counts = new HashMap<>();
		Map<Character, Integer> newMap = new HashMap<>();
		for (Map<Character, Set<String>> map : mapsList ){
			for (Character chr : map.keySet()){
				if (!counts.containsKey(chr)) {
    				counts.put(chr, new HashMap<>());
				}
				for (String str : map.get(chr)){
					if (counts.get(chr).containsKey(str)){
						counts.get(chr).put(str,counts.get(chr).get(str)+1);
					}
					else{
						counts.get(chr).put(str, 1);
					}
				}
				int max = 0;
				for (int value : counts.get(chr).values()) {
    				if (value > max) {
        			max = value;
    				}
				}
				newMap.put(chr, max);
			}
		}

		return newMap;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		Comparator <Integer> comp = new Comparator<Integer>() {
        @Override
        public int compare(Integer a, Integer b){
			double A = Math.cos(a%p);
    		double B = Math.cos(b%p);
    		return Double.compare(A, B);
		}
		};
		List<Integer> newlst = new ArrayList<>(lst);
		Collections.sort(newlst , comp);
		return newlst;
	}
}
