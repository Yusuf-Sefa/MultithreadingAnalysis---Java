import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class Main {

    public static final int N=100000;
    public static final int M=50000;

    public static void main(String[] args) throws Exception {
        Random rand= new Random();

        // Main lists and the list where sub-arrays will be collected are defined here.
        List<Integer> list= new ArrayList<>();
        List<List<Integer>> list2D= new ArrayList<>();
        List<List<Integer>> subArrayList= new ArrayList<>();


        /*
         * Operations to fill 1D and 2D lists and then partition them into sub-arrays are performed here.
         * Comment out the other process depending on which array type you want to process.
         */
        fillRandomArray(list, N, rand, 1, 10); createSubArrays(list, subArrayList);
        //fillRandomArray(list2D, N, N, rand, 1, 10); createSubArrays2D(list2D, subArrayList);

        Thread threads[]= new Thread[subArrayList.size()];

        System.out.println("One thread time: "+processTimeWithoutThreads(subArrayList));
        System.out.println("Multiple thread time: "+processTimeWithThreads(subArrayList, threads));

    }


    // Method that fills a 1D or 2D list with random numbers within given boundaries.
    public static void fillRandomArray(List<Integer> l, int lenght, Random rand, int low, int high)
    {
        for(int i=0;i<lenght;i++)
            l.add(rand.nextInt(high-low)+low);
        
    }
    public static void fillRandomArray(List<List<Integer>> l, int row, int col, Random rand, int low, int high)
    {
        List<Integer> l2;
        for(int i=0;i<row;i++)
        {
            l.add(l2= new ArrayList<>());
            for(int k=0;k<col;k++)
                l2.add(rand.nextInt(high-low)+low);

        }  
    }


    // Method that prints the elements of a 1D or 2D list to the terminal.
    public static void displayArray(List<Integer> l)
    {
        int lenght=l.size();
        for(int i=0;i<lenght;i++)
            System.out.println(i+": "+l.get(i));

    }
    public static void displayArray2D(List<List<Integer>> l)
    {
        int row= l.size();
        int col= l.get(0).size();
        for(int i=0;i<row;i++)
            for(int k=0;k<col;k++)
                System.out.println("("+i+","+k+"): "+l.get(i).get(k));

    }


    // Method specifically for displaying the 2D sub-array list.
    public static void displaySubArrayList(List<List<Integer>> subarrayList)
    {
        int row= subarrayList.size();

        for(int i=0;i<row;i++)
        {
            int col= subarrayList.get(i).size();
            System.out.println();
            for(int k=0;k<col;k++)
                System.out.println("("+i+", "+k+") : "+subarrayList.get(i).get(k));
        }
    }


    // Partitions a given 1D or 2D array as desired and adds these parts to another 2D list.
    public static void createSubArrays(List<Integer> mainList, List<List<Integer>> subArrayList)
    {
        int lenght=mainList.size();

        for(int i=0;i<lenght;i+=M)
        {
            if(i+M < lenght)
            {
                int end=i+M;
                subArrayList.add(List.of(mainList.subList(i, end).toArray(new Integer[0])));
            }
            else
            {
                int end=lenght;
                subArrayList.add(List.of(mainList.subList(i, end).toArray(new Integer[0])));
            }
        }
    }
    public static void createSubArrays2D(List<List<Integer>> mainList, List<List<Integer>> subArrayList)
    {
        for(int i=0;i<N;i++)
        {
            subArrayList.add(List.of(mainList.get(i).toArray(new Integer[0])));
        }
    }
    

    // Method that takes a 2D array, applies the 4 operations for each sub-list, 
    // and prints the results without using Multithreading.
    public static void processesWithoutThreads(List<List<Integer>> subArrayList)
    {

        for(List<Integer> l: subArrayList)
        {
            int negativeNumCount=0;
            int positiveNumCount=0;
            boolean areThereNegative=true;
            boolean areTherePositive=true;
    
            int lenght = l.size();
            for(int i=0;i<lenght;i++)
            {
                if(l.get(i) < 0)
                    negativeNumCount++;
                if(l.get(i) > 0)
                    positiveNumCount++;
            }

        if(negativeNumCount == 0)
            areThereNegative=false;
        if(positiveNumCount == 0)
            areTherePositive=false;

        /*System.out.println((areThereNegative) ? "There are negative number" : "There aren't negative number");
        System.out.println("Negative number count: "+negativeNumCount);

        System.out.println((areTherePositive) ? "There are positive number" : "There aren't positive number");
        System.out.println("Positive number count: "+positiveNumCount);

        System.out.println();*/
        }

    }


    // Methods used to measure processing times.
    public static long processTimeWithoutThreads(List<List<Integer>> subArrayList)
    {
        long startTime=System.nanoTime();
        processesWithoutThreads(subArrayList);
        long stopTime=System.nanoTime();
        return (stopTime-startTime) / 1000;
    }
    public static long processTimeWithThreads(List<List<Integer>> subArrayList, Thread threads[])
    {
        long startTime=System.nanoTime();
        for(int i=0;i<subArrayList.size();i++)
        {
            threads[i]=new Thread(new Processes(subArrayList.get(i)));
            threads[i].start();
        }

        for(int i=0;i<subArrayList.size();i++)
        {
            try {
				threads[i].join();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
        }
        long stopTime=System.nanoTime();

        return (stopTime-startTime) / 1000;
    }

}





