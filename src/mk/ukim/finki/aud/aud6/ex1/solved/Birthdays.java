package mk.ukim.finki.aud.aud6.ex1.solved;

import mk.ukim.finki.dataStructures.hashtable.CBHT;
import mk.ukim.finki.dataStructures.hashtable.MapEntry;
import mk.ukim.finki.dataStructures.sll.SLLNode;

import java.util.HashMap;

/**
 * <h2>Exercise 1: Birthdays</h2>
 *
 * <h3>Description</h3>
 * <p>A statistics office is studying how many people were born in each
 * month. Given their birth dates and a month, report how many people
 * were born in that month. If there are none, report {@code Empty}.</p>
 *
 * <h3>Example</h3>
 * <pre>
 * Birth dates: 20.7.1976, 16.7.1988, 18.7.1966, 5.6.1988
 * Month: 7
 * Result: 3
 * </pre>
 *
 * <h3>Source</h3>
 * <p>05_Heshiranje.pdf, pages 14-16.</p>
 */
public class Birthdays
{
    /**
     * Counts the people born in the requested month.
     *
     * @param birthDates birth dates in day.month.year format
     * @param month      the month to query, from 1 to 12
     * @return the count as text, or {@code Empty} if nobody was born in that month
     */
    public String countByMonth(String[] birthDates, int month)
    {
        CBHT<Integer, Integer> hashMap = new CBHT<>(birthDates.length * 2 + 1);

        for (String birthDate : birthDates)
        {
            String[] parts = birthDate.split("\\.");
            int month1 = Integer.parseInt(parts[1]);

            SLLNode<MapEntry<Integer, Integer>> result = hashMap.search(month1);

            if (result != null)
            {
                Integer numPeople = result.element.value;
                Integer newValue = numPeople + 1;
                hashMap.insert(month1, newValue);
            }
            else
            {
                hashMap.insert(month1, 1);
            }
        }

        SLLNode<MapEntry<Integer, Integer>> result = hashMap.search(month);

        if (result == null)
        {
            return "Empty";
        }
        else
        {
            return result.element.value.toString();
        }
    }

    public String countByMonthJava(String[] birthDates, int month)
    {
        HashMap<Integer, Integer> hashMap = new HashMap<>();

        for (String birthDate : birthDates)
        {
            String[] parts = birthDate.split("\\.");
            int month1 = Integer.parseInt(parts[1]);

            Integer numPeople = hashMap.get(month1);

            if (numPeople == null)
            {
                hashMap.put(month1, 1);
            }
            else
            {
                hashMap.put(month1, numPeople + 1);
            }

        }
        return hashMap.get(month) == null ? "Empty" : hashMap.get(month).toString();
    }

}
