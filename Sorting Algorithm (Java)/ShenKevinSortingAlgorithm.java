import java.util.*;
import java.io.*;

/**
 * Write a description of class ShenKevinSortingAlgorithm here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ShenKevinSortingAlgorithm
{
    private Scanner scan;
    private Scanner input = new Scanner(System.in);
    private ArrayList<Integer> numList = new ArrayList<Integer>();
    private int[] arr;
    private Timer timer = new Timer();
    private String fileName;
    private static long opCounter;
    boolean programStop;
    public ShenKevinSortingAlgorithm(){
        acceptFile();
        System.out.println("");
        
        programStop=false;
        while(programStop==false){
            menu();
        }

    }
    
    public void menu(){
        
        
        System.out.println("> Menu: ");
        System.out.println("(1) My sort");
        System.out.println("(2) Random sort");
        System.out.println("(3) Bubble sort");
        System.out.println("(4) Quick sort");
        System.out.println("(5) Change file");
        System.out.println("(0) Stop program");
        System.out.println("");
        
        
        //process user input and handle exceptions
        int sortToUse;
        
        while(true){
            try{
                System.out.println("Which sort to use?: ");
                sortToUse = input.nextInt();
                input.nextLine();
                if(sortToUse<0 || sortToUse>5){
                    System.out.println("Invalid input");
                    continue;
                }
                break;
            }catch(InputMismatchException e){
                System.out.println("Error: "+e);
                input.nextLine(); 
            }
        }
        
        
        //start operation counter and timer outside of the sorting algorithm
        opCounter=0;
        timer.startTimer();
        switch (sortToUse){
            case 1:
                Checker.checkResults(mySort(arr),true);
                break;
                
            case 2:
                Checker.checkResults(myRandomSort(arr),true);
                break;
                
            case 3:
                Checker.checkResults(bubbleSort(arr),true);
                break;
                
            case 4:
                Checker.checkResults(QuickSort.quickSort(arr),true);
                break;
                
            case 5:
                acceptFile();
                break;
            
            case 0:
                programStop=true;
                break;
                
            
        }
        timer.endTimer();
        System.out.println("Time: "+timer);
        System.out.println("Operation cycles: "+opCounter);
            
    
    }
    
    public static int[] mySort(int[] arr){
        int[] tempArr = Arrays.copyOf(arr, arr.length);
        for (int i=0; i<tempArr.length; i++){
            opCounter++;
            int currValue=tempArr[i];
            opCounter++;
            int j=i-1;
            opCounter++;
            //set j to be the previous index
        
            while(j>=0 && tempArr[j]>currValue){
                //check if the j's value is bigger than current value
                //if it is:
                opCounter++;
                //move j value 1 index to the right
                tempArr[j+1]=tempArr[j];
                opCounter+=
                //move j down
                j--;
                opCounter++;
            }
            
            //until j is no longer bigger than current value or j is at the end
            //set j to be current value
            tempArr[j+1]=currValue;
            opCounter++;
        }
        
        return tempArr;
    }
    
    public static int[] myRandomSort(int[] arr){
        int[] tempArr = Arrays.copyOf(arr, arr.length);
        boolean isSorted=false;
        while(isSorted==false){
            
            
            for(int i=0; i<tempArr.length/2;i++){
                //randomly swap 2 values of the array
                int index1 = (int)(Math.random()*tempArr.length);
                int index2 = (int)(Math.random()*tempArr.length);
                int tempValue=tempArr[index1];
                opCounter++;
                tempArr[index1]=tempArr[index2];
                opCounter++;
                tempArr[index2]=tempValue;
                opCounter++;
            }
            isSorted=true;
            
            //check if the array is correctly sorted
            for(int i=0; i<tempArr.length-1;i++){
                opCounter++;
                if(tempArr[i] > tempArr[i+1]){
                    isSorted=false;
                    opCounter++;
                    break;
                }
            }
        }
        return tempArr;
        
        
        
    }
    
    public static int[] bubbleSort(int[] input) {
        // Work on a copy so the caller's array isn't mutated.
        // Using Arrays.copyOf is faster and clearer than a manual for-loop copy.
        int[] data = Arrays.copyOf(input, input.length);

        // Outer loop: we make (n - 1) passes through the array.
        // After pass i, the i largest values are guaranteed to be at the end.
        for (int i = 0; i < data.length - 1; i++) {
            
            // Inner loop: compare each adjacent pair (data[j], data[j+1]).
            // The "- i" trick lets us skip the already-sorted tail — by pass i
            // we know the last i positions are correct and don't need re-checking.
            for (int j = 0; j < data.length - 1 - i; j++) {
                opCounter++;
                // If the left value is bigger than the right, swap them.
                if (data[j] > data[j + 1]) {
                    int temp = data[j];
                    data[j] = data[j + 1];
                    opCounter++;
                    data[j + 1] = temp;
                    opCounter++;
                }
            }
        }

        return data;
    }
    
    
    
    public void printArray(int[] x){
        //loop and print each item of the array as a new line
        for(int a : x){
            System.out.println(a);
        }
    }
    
    public void acceptFile(){
        //process user input for files to import
        while(true){
            try{
                System.out.println("File to import: ");
                fileName = input.nextLine();
                scan = new Scanner(new File(fileName));
                break;
            }catch(FileNotFoundException e){
                System.out.println("File Not Found");
            }
        }
        
        //convert values from a file into arraylist, then into array
        boolean moreLines=true;
        int numLines=0;
        numList.clear();
        while(moreLines){
            try{
                numList.add(Integer.parseInt(scan.nextLine()));
                numLines++;
            }catch(NoSuchElementException | NumberFormatException e){
                moreLines=false;
                System.out.println("Imported");
            }
        }
        arr = new int[numList.size()];
        for(int i=0; i<numList.size();i++){
            arr[i]= numList.get(i);
        }
    }
    
    public static void incrementOpCounter(){
        opCounter++;
    }
    
}

class Checker
{
 /**
     * Sort result checker.
     * 
     * This modular method will check any given array of integers and 
     * return true if the values are correctly sorted or false if there
     * are any errors. Setting the parameter boolean reporting to true
     * will also output the results to the screen.
     * 
     * @param theArray  The array of integers that you want to check
     * @param report    True if you want results displayed to the screen
     * @return boolean  True if the values are in numerical order
     * 
     * @author Jordan Cohen
     * @version April 2014
     */
    public static boolean checkResults (int[] theArray, boolean report)
    {
        System.out.println("Checking Validity");
        boolean stillValid = true;
        int counter = 0;
        while (stillValid && counter < theArray.length - 1)
        {
            if (theArray[counter] > theArray[counter + 1])
            {
                stillValid = false;
            }
            counter++;
        }
        if (report)
        {
            if (stillValid)
            {
                System.out.println("Checked " + theArray.length + " values. Sort is valid");
            }
            else
            {
                System.out.println("Checked " + theArray.length + " values. Found error at " + counter);
            }
        }

        return stillValid;
    }
}

/**
 * A very simply Timer class that functions as a virtual stopwatch.
 * 
 * This can be used as a semi-accurate method of measuring the elapsed time
 * while some code is running. It can be used as a timer in a game, or to
 * track the efficiency of some procedure. Methods for stop, start and reset
 * allow easy control of Timer objects. Methods are included that return 
 * seconds (as an int), milliseconds (as a float) or a formatted String.
 * 
 * @author Jordan Cohen
 * @version v1.0.2
 */
class Timer
{
    private long startTime;
    private long endTime;

    /**
     * Constructor does nothing... however, I avoided making this class static so
     * that multiple Timers could be used simultaneously.
     */
    public Timer ()
    {
        // nothing
    }

    /**
     * Start the Timer
     */
    public void startTimer()
    {
        startTime = System.nanoTime();
    }

    /**
     * Stop the Timer
     */
    public void endTimer ()
    {
        endTime = System.nanoTime();
    }

    /**
     * Reset the Timer
     */
    public void resetTimer ()
    {
        startTime = 0;
        endTime = 0;
    }

    /**
     * Returns elapsed time as a neatly formatted String. Most practical for
     * applications where output (rather than calculation) is the goal. The
     * exact format will depend on the time elapsed - either ms, sec, or min:sec.
     * 
     * @return String   neatly formatted display of time elapsed
     */
    public String toString ()
    {
        if ((endTime - startTime) < 1000000)
        {
            return (endTime - startTime) + "ns";
        }
        // Less than 1 second
        if ((endTime - startTime)/1000000000 < 1)
        {
            return getTimeInMilliseconds() + " ms";
        }
        else if ((endTime - startTime)/1000000000 < 60)
        {
            return getTimeInPreciseSeconds() + " sec";
        }
        
        int minutes = getTimeInSeconds() / 60;
        float seconds = getTimeInPreciseSeconds() - ((float)minutes * 60);
        return minutes + " min " + seconds + " sec";
    }
    
    /**
     * Return the elapsed time in seconds. This assumes that the timer has already
     * been started and stopped (but not reset). For very short durations, this will
     * return zero even though some time has elapsed.
     * 
     * @return int  The number of seconds elapsed, as an int.
     */
    public int getTimeInSeconds ()
    {
        return (int)((double)(endTime - startTime) / 1000000000.0);
    }
    
    /**
     * Return the elapsed time in seconds. This assumes that the timer has already
     * been started and stopped (but not reset). For very short durations, this will
     * return zero even though some time has elapsed.
     * 
     * @return float  The number of seconds elapsed, as an int.
     */
    public float getTimeInPreciseSeconds ()
    {
        return (float)((double)(endTime - startTime) / 1000000000.0);
    }
    

    /**
     * Return the elapsed time in seconds. This assumes that the timer has already
     * been started and stopped (but not reset). This will return the value as a 
     * float and is most useful for shorter durations where second is not accurate
     * enough.
     * 
     * @return float  The number of milliseconds elapsed, as a float.
     */
    public float getTimeInMilliseconds ()
    {
        return (float)((double)(endTime - startTime) / 1000000.0);
    }

}
//pivot:
//an item from the array, must fullfilling 3 condition after we sorted it
/*
 * 1, Pivot is at its correct index in final, sorted array
 * 2, Items to the left are smaller
 * 3, Items to the right are larger
 */
class QuickSort
{
    //partition: moving all numbers lower than the pivot to the left of it
    //           moving all numbers larger than the pivot to the right of it
    int partition(int a[], int low, int high)
    {
        //pick the last index as the pivot
        int pivot = a[high]; 
        ShenKevinSortingAlgorithm.incrementOpCounter();
        
        //initialised the scanning pointer
        int i = (low-1);
        ShenKevinSortingAlgorithm.incrementOpCounter();
        for (int j=low; j<high; j++)
        {
            ShenKevinSortingAlgorithm.incrementOpCounter();
            // If current element is smaller than or equal to pivot
            
            if (a[j] <= pivot)
            {
                //move the 
                i++;
                ShenKevinSortingAlgorithm.incrementOpCounter();

                int temp = a[i];
                ShenKevinSortingAlgorithm.incrementOpCounter();
                a[i] = a[j];
                ShenKevinSortingAlgorithm.incrementOpCounter();
                a[j] = temp;
                ShenKevinSortingAlgorithm.incrementOpCounter();
            }
        }

        int temp = a[i+1];
        ShenKevinSortingAlgorithm.incrementOpCounter();
        a[i+1] = a[high];
        ShenKevinSortingAlgorithm.incrementOpCounter();
        a[high] = temp;
        ShenKevinSortingAlgorithm.incrementOpCounter();

        return i+1;
    }


    /* The main function that implements QuickSort()
      a[] --> Array to be sorted,
      l  --> Starting index,
      h  --> Ending index */
    void sort(int a[], int l, int h)
    {
        ShenKevinSortingAlgorithm.incrementOpCounter();
        if (l < h)
        {
            
            int pi = partition(a, l, h);
            ShenKevinSortingAlgorithm.incrementOpCounter();


            // Recursively sort elements before
            // partition and after partition
            sort(a, l, pi-1);
            
            sort(a, pi+1, h);
        }
    }

    // Driver program
    public static int[] quickSort(int[] arr)
    {
        int a[] =Arrays.copyOf(arr, arr.length);
        ShenKevinSortingAlgorithm.incrementOpCounter();
        int n = a.length;
        ShenKevinSortingAlgorithm.incrementOpCounter();

        QuickSort ob = new QuickSort();
        ob.sort(a, 0, n-1);
    
        //output
        return a;
    }
}

