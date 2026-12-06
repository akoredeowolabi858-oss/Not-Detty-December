import java.util.Arrays;
public class Day4Dinner{
	
         public static void main(String [] args){
         
         int [] numbers1 = {3,6,44,2,9,};
         int [] numbers2 = {7,4,2,11,3,8};
         System.out.print("Sorted numbers: " + Arrays.toString(mergeArray(numbers1,numbers2)));
         
         
         System.out.println();
         }


    public static int[] Sorting(int [] numbers){
    
    		
    		
         for (int index = 0; index < numbers.length; index++){
         
         	for(int count = 1; count <= numbers.length-1; count++){
         
         		if(numbers[count -1] > numbers[count]){
         		
         			int temp = numbers[count];
         			numbers[count] = numbers[count -1];
         			numbers[count-1] = temp;
         		
         		
         		}
         
         	}
         
         }
            
         return (numbers);
         
         
   }
   public static int[] mergeArray(int [] firstArray,int[] secondArray){
		 firstArray = Sorting(firstArray);
		 secondArray = Sorting(secondArray);
		int [] newArray = new int [firstArray.length + secondArray.length];
		int newArrayIndex= 0;
		for (int index = 0; index< firstArray.length; index++){
			newArray[newArrayIndex] = firstArray[index];
			newArrayIndex++;
		}
		for (int index = 0; index< secondArray.length; index++){
			newArray[newArrayIndex] = secondArray[index];
			newArrayIndex++;
		}
		 newArray = Sorting(newArray);
		 
		 return newArray;
	
	}
        
         
}
         
         
