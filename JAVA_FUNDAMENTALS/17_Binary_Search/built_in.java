package TOPIC_15;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class built_in {

 public static void main(String[] args) {

     int[] sortedArr = {10, 20, 30, 40, 50};
     int arrIndex = Arrays.binarySearch(sortedArr, 30);

     System.out.println("Arrays.binarySearch index: " + arrIndex);

     List<String> names = Arrays.asList("Zara", "Alex", "Mia");
     int linearIndex = names.indexOf("Alex");
     System.out.println("List.indexOf index: " + linearIndex);

     Collections.sort(names);
     int colIndex = Collections.binarySearch(names, "Zara");
     System.out.println("Collections.binarySearch index: " + colIndex);
 }
}

