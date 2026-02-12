package javaprograms7;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

public class HapMapPratices {

	public static void main(String[] args) { // object

		HashMap<Integer, String> items = new HashMap<Integer, String>(); // integer String float double

		// HashMap items = new HashMap();

		items.put(101, "Ind"); // HashMap contanics key and value format.

		items.put(102, "Aus"); // HashMap Key cannot allowed duplicate elements

		items.put(103, "SA"); // HashMap values can allowed duplicate elements

		items.put(104, "Eng"); // HashMap Key can allowed one null value

		items.put(105, "WI"); // HashMap values can allowed multiple null value

		items.put(106, "Pak"); // Entry is a Key and value fair

		items.put(null, "Ban");

		items.put(107, null);

		System.out.println(items.get(105));

		System.out.println(items.entrySet());

		System.out.println(items.keySet());

		for (Integer i : items.keySet()) {

			// System.out.println(i);

		}

		// System.out.println(items.isEmpty());

		// System.out.println(items.containsKey(104));

		// System.out.println(items.containsValue("Siva"));

		Set<Entry<Integer, String>> it = items.entrySet();

		Iterator<Entry<Integer, String>> its = it.iterator();

		while (its.hasNext()) {

			Entry<Integer, String> s = its.next();

			System.out.println(s.getKey() + " " + s.getValue());
		}

	}

}
