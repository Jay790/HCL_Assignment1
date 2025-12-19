package Hcl_Assignment1;
import java.util.*;
public class StringOperations {
        public static void main(String[] args) {

            String s = "  Hello Java World  ";
            String s2 = "Hello Java World";

            System.out.println("Length: " + s.length());
            System.out.println("Is Empty: " + s.isEmpty());
            System.out.println("CharAt(3): " + s2.charAt(3));
            System.out.println("ToString: " + s.toString());
            System.out.println("Equals: " + s.equals(s2));
            System.out.println("CompareTo: " + s.compareTo(s2));
            System.out.println("Contains 'Java': " + s.contains("Java"));
            System.out.println("IndexOf 'o': " + s.indexOf('o'));
            System.out.println("LastIndexOf 'o': " + s.lastIndexOf('o'));
            System.out.println("StartsWith '  He': " + s.startsWith("  He"));
            System.out.println("EndsWith '  ': " + s.endsWith("  "));
            System.out.println("Matches letters only: " + s2.matches("[A-Za-z ]+"));
            System.out.println("Substring(2,7): " + s.substring(2, 7));
            System.out.println("To Lower Case: " + s.toLowerCase());
            System.out.println("Trim: '" + s.trim() + "'");
            System.out.println("Replace Java with Python: " + s.replace("Java", "Python"));
            String[] words = s.trim().split(" ");
            System.out.println("Split words:");
            for (String w : words)
                System.out.println(w);

            String joined = String.join("-", words);
            System.out.println("Joined: " + joined);

            int num = 50;
            String value = String.valueOf(num);
            System.out.println("ValueOf: " + value);
        }
    }

