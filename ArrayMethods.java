import java.util.Arrays;
/**
 * ArrayMethods hereperforms basic operations of an integer array.
 * @author Lorence Sacco Salerno
 * @version v1.7.2.26
 * @since 04/17/2026
 */
public class ArrayMethods
{
    private int[] myArray = {7, 8, 8, 3, 4, 9, 8, 7};

    /**
     * Method using for each with counter to return number of elements
     * @return number of elements in the array
     */
    public int count (){
        int count=0;
        for(int value:myArray){
            count ++;
        }
        return count;
    }

    /**
     * Method using for each to sum elements in myArray
     * @return sum of elements values in myArray
     */
    public int sum (){
        int accumulator=0;
        for(int value:myArray){
            accumulator +=value;
        }
        return accumulator;
    }

    /**
     * Method using for each to average elements in myArray
     * @return average of elements values in myArray
     */
    public double average (){
        return (double) sum()/count();
    }

    /**
     * Finds the largest value in the array
     * @return the maximum value in myArray
     */
    public int findMax(){
        int max;
        max = myArray[0];
        for(int value:myArray){
            if(value>max)
                max=value;
        }
        return max;
    }

    /**
     * Finds the index of the largest value in the array
     * @return the index of the maximum value in myArray
     */
    public int findIndexOfMax(){
        int max;
        int index=0; //index of largest value
        max = myArray[0];
        for(int i = 0;i<myArray.length; i++){
            if(myArray[i]>max){
                max=myArray[i];
                index = i;
            }
        }
        return index;
    }

    /**
     * Method to find right most index of key. If not found return -1
     * @param key value to be assessed
     * @return right most index of key passed in
     */
    public int findLast(int key){
        int index = -1;
        for (int i = myArray.length-1;i>=0;i--){
            if(myArray[i]==key){
                index=i;
                return index;
            }
        }
        return index;
    }

    /**
     * 
     */
    public int[ ] findAll(int key){
        int instances = 0;//Number of time the key is found
        for (int i=0;i<myArray.length;i++){
            if (myArray[i]==key){
                instances++;
            }
        }
        int[] indices = new int[instances];
        int element = 0;
        for (int i=0;i<myArray.length;i++){
            if (myArray[i]==key){
                indices[element]=i;
                element++; 
            }
        }
        return indices;
    }

    /**
     * 
     */
    public int [] copyArray(){
        return Arrays.copyOf(myArray,myArray.length);
    }

    /**
     * 
     */
    public int[] getArray(){
        return myArray;
    }

    /**
     * 
     */
    public int[] reverseArray(int[] inArray){
        // for (int left=0,right=inArray.length-1;left<right;left++,right--){
            // int temp= inArray[left];
            // inArray[left]=inArray[right];
            // inArray[right]=temp;
        // }
        // return inArray;
        
        int[] newArray = new int[inArray.length];
        int indexInArray=inArray.length-1;
        for(int i=0;i<newArray.length;i++){
            newArray[i]=inArray[indexInArray];
            indexInArray--;
        }
        return newArray;
    }

        /**
         * prints an int array, nicely formatted 
         * @param inArray int array to printwht
         */
        public void print(int[ ] inArray) 
        {
        System.out.print("{");
        int i;
        //print elements before the last, seperated by commas
        for (i = 0; i < inArray.length - 1; i++)
            System.out.print(inArray[i] + ", ");
        // print last element. Careful here to handle length 0
        if (inArray.length > 0)
            System.out.print(inArray[i]);
        System.out.println("}");
    }

}// end ArrayMethods