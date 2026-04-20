
/**
 * Write a description of class ArrayMethods here.
 *
 * @author Lorence Sacco Salerno
 * @version v1.7.1.26
 * @since 04/17/2026
 */
public class ArrayMethods
{
    private int[ ] myArray ={7, 8, 8, 3, 4, 9, 8, 7};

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

}
// end ArrayMethods