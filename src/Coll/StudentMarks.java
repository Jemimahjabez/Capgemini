package Coll;
import java.util.*;
public class StudentMarks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> input=new ArrayList<>();
		input.add("John,85");
		input.add("Asha,99");
		input.add("Ravi,99");
		
		HashMap<String,Integer> map=new HashMap<>();
		for(String entry:input) {
			if(!entry.contains(",")) {
				continue;
			}
			String[] parts=entry.split(",");
			String name=parts[0].trim().toLowerCase();
			name=name.substring(0,1).toUpperCase() + name.substring(1);
			
			int score=Integer.parseInt(parts[1]);
			
			if(map.containsKey(name)) {
				if(score>map.get(name)) {
					map.put(name, score);
				}
			}else {
				map.put(name, score);
			}
		}
		ArrayList<String>students=new ArrayList<>(map.keySet());
		Collections.sort(students);
		for(String student:students) {
			System.out.println(student+":"+map.get(student));
		}
		String highestStudent=null;
		String lowestStudent=null;
		int highest=Integer.MIN_VALUE;
		int lowest=Integer.MAX_VALUE;
		
		for(String student:map.keySet()) {
			int score=map.get(student);
			if(score>highest) {
				highest=score;
				highestStudent=student;
			}
			if(score<lowest) {
				lowest=score;
				lowestStudent=student;
			}
		}
		System.out.println("Highest "+highestStudent+" "+highest);
		System.out.println("Lowest "+lowestStudent+" "+lowest);
		ArrayList<String> above90= new ArrayList<>();
		for(String student:map.keySet()) {
			if(map.get(student)>90) {
				above90.add(student);
			}
		}
		System.out.println("Above 90"+above90);

	}

}
/*Problem Statement:
You are asked to write a simple Java program that manages student marks using collections.
 The program will first take a list of student names and their scores in the form of an ArrayList of strings, 
 where each entry looks like "John,85" or "Asha,92". Your task is to parse this list and store the data in a HashMap<String, Integer>
where the key is the student’s name and the value is the score. If a student appears more than once in the list, 
you must update the score to keep only the highest marks for that student. 
After building the map, the program should display: (1) the list of all students sorted alphabetically using the keys of the map,
 (2) the highest and lowest scorer based on the stored values, and (
 3) all students who scored above 90 using a new ArrayList<String> created from the map. 
 Assume the input list may contain extra spaces or inconsistent casing,
  so you must clean and normalize names (trim spaces and convert to proper case). 
  Ignore invalid entries that don't follow the "name,score" format.
   The goal is to practice basic data cleaning, map insertion rules, list iteration, and simple sorting using Java Collections.*/