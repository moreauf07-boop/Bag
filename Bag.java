import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * Generic Bag ADT implementation using a HashMap to store element counts.
 * The Bag models a multiset: duplicates are allowed, order is not preserved.
 *
 * @param <T> the type of elements stored in the bag
 */
public class Bag<T> {
    // Internal representation: map from item to its occurrence count
    private final Map<T, Integer> counts;

    // Constructor
    public Bag() {
        this.counts = new HashMap<>();
    }

    /**
     * Add an item to the bag. If the item already exists, increment its count.
     *
     * @param item the item to add
     */
    public void add(T item) {
        counts.put(item, counts.getOrDefault(item, 0) + 1);
    }

    /**
     * Remove one occurrence of the specified item from the bag.
     * If the item does not exist, this method does nothing.
     *
     * @param item the item to remove
     */
    public void remove(T item) {
        Integer current = counts.get(item);
        if (current == null) {
            return; // item not present
        }
        if (current > 1) {
            counts.put(item, current - 1);
        } else {
            counts.remove(item);
        }
    }

    /**
     * Check whether the bag contains at least one occurrence of the item.
     *
     * @param item the item to check
     * @return true if the item exists in the bag, false otherwise
     */
    public boolean contains(T item) {
        return counts.containsKey(item);
    }

    /**
     * Return the number of occurrences of the specified item.
     *
     * @param item the item to count
     * @return the count of the item, or 0 if not present
     */
    public int count(T item) {
        return counts.getOrDefault(item, 0);
    }

    /**
     * Return the total number of items in the bag (sum of counts).
     *
     * @return total size of the bag
     */
    public int size() {
        int total = 0;
        for (int c : counts.values()) {
            total += c;
        }
        return total;
    }

    /**
     * Return a string representation of the bag contents as item:count pairs.
     *
     * @return string describing bag contents
     */
    @Override
    public String toString() {
        if (counts.isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        Set<Map.Entry<T, Integer>> entries = counts.entrySet();
        boolean first = true;
        for (Map.Entry<T, Integer> e : entries) {
            if (!first) {
                sb.append(", ");
            }
            sb.append(e.getKey()).append(":").append(e.getValue());
            first = false;
        }
        sb.append("}");
        return sb.toString();
    }

    // Demo main method to show usage
    public static void main(String[] args) {
        // Create a Bag of Strings
        Bag<String> bag = new Bag<>();

        // Add several elements including duplicates
        bag.add("screw");
        bag.add("nail");
        bag.add("screw");
        bag.add("washer");
        bag.add("screw");
        bag.add("nail");

        // Print bag contents
        System.out.println("Initial bag contents: " + bag); // e.g., {screw:3, nail:2, washer:1}
        System.out.println("Total items in bag: " + bag.size());

        // Test contains method
        System.out.println("Contains 'screw'? " + bag.contains("screw")); // true
        System.out.println("Contains 'bolt'? " + bag.contains("bolt"));   // false

        // Test count method
        System.out.println("Count of 'screw': " + bag.count("screw")); // 3
        System.out.println("Count of 'washer': " + bag.count("washer")); // 1

        // Remove an element (one occurrence)
        bag.remove("screw");

        // Print bag contents again
        System.out.println("After removing one 'screw': " + bag); // screw count reduced by 1
        System.out.println("Count of 'screw' now: " + bag.count("screw")); // 2

        // Remove all occurrences of an item by calling remove repeatedly (example)
        bag.remove("washer"); // washer removed (count goes from 1 to 0)
        System.out.println("After removing 'washer': " + bag);
        System.out.println("Contains 'washer'? " + bag.contains("washer")); // false
        System.out.println("Count of 'washer': " + bag.count("washer")); // 0
    }
}
