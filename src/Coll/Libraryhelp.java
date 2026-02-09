package Coll;
import java.util.*;
public class Libraryhelp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> input=new ArrayList<>();
		input.add("Fiction:Harry Potter");
        input.add("Science:A Brief History of Time");
        input.add("Fiction:Harry Potter");
        input.add("Science:Cosmos");
        input.add("History:Sapiens");
        HashMap<String, ArrayList<String>> map=new HashMap<>();
        
        HashSet<String>addedBooks=new HashSet<>();
        int totalBooks=0;
        int discardedBooks=0;
        for(String record:input) {
        	String[] parts=record.split(":");
        	String category=parts[0];
        	String bookName=parts[1];
        	totalBooks++;
        	
        	if(addedBooks.contains(bookName)) {
        		discardedBooks++;
        		continue;
        	}
        	if(!map.containsKey(category)) {
        		map.put(category,new ArrayList<>());
        	}
        	map.get(category).add(bookName);
        	addedBooks.add(bookName);
        }
        
        for(String category: map.keySet()) {
        	Collections.sort(map.get(category));
        }
        
        ArrayList<String>categories=new ArrayList<>(map.keySet());
        Collections.sort(categories);
        
        for(String category:categories) {
            System.out.println(category+":"+map.get(category));

        }
        System.out.println("Total books "+ totalBooks);
        System.out.println("discarded "+discardedBooks);

	}

}
/*You are developing a small library helper tool that organizes books using Java Collections.
 *  The program receives an ArrayList<String> where each element represents a book record in the format "Category:BookName",
 *   such as "Fiction:Harry Potter" or "Science:A Brief History of Time". 
 *   Your task is to process this list and build a HashMap<String, ArrayList<String>> 
 *   where each key is a book category and each value is an Alphabetically sorted list of book names belonging to that category.
 *    If the same book appears more than once under the same category, only keep one copy. 
 *    If a book appears under multiple categories due to data errors, it should be placed only in the first category where it appears,
 *     ignoring later duplicates. The program must also generate a separate ArrayList<String> listing all unique categories sorted alphabetically,
 *      and count how many total books were processed and how many were discarded due to duplication.
 *       Assume input may contain invalid entries missing the “:” separator—such records should be skipped. 
 * The goal is to practice parsing strings, using maps with lists, removing duplicates, and performing sorting operations using basic Java Collections.*/
 */