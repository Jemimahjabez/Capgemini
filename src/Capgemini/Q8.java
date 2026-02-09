package Capgemini;
import java.util.*;
public class Q8 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		int vowels=0, consonants=0;
		for(int i=0;i<s.length();i++) {
			char c=s.charAt(i);
			if(c>='a'&&c<='z') {
				if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u') {
					vowels++;
				}else {
					consonants++;
				}
			}
		}
		System.out.println(vowels);
		System.out.println(consonants);

	}

}
