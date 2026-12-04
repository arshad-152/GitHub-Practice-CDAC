package arrays;

import java.util.Arrays;

public class Assi1 {

	public static void main(String[] args) {

		int [] arr = {1,2,3,4,5,6};
		
		reverseTheArray(arr);
		
		System.out.println(Arrays.toString(arr));

	}
	
	public static void reverseTheArray(int [] numbers) {
		
		int first = 0;
		int last = numbers.length-1;
		
		while (first < last) {
			
			if(numbers[first] != numbers[last]) {
				
				int temp = numbers[first];
				numbers[first] = numbers[last];
				numbers[last] = temp;
				
				first++;
				last--;
				
			}
		}
		
		
	}
}
	


