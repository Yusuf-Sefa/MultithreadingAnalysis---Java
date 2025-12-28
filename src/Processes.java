import java.util.ArrayList;
import java.util.List;

// Class to be used as a separate thread.
public class Processes  implements Runnable {

    List<Integer> list= new ArrayList<>();
    private int lenght;

    Processes (List<Integer> list)
    {
        this.list=list;
        lenght=list.size();
    }

    @Override
    public void run() {

        processes();
    }

    // Method that applies the required 4 operations (positive/negative checks) 
    // to the list passed as a parameter and prints the results to the screen.
    public void processes()
    {
            int negativeNumCount=0;
            int positiveNumCount=0;
            boolean areThereNegative=true;
            boolean areTherePositive=true;

            for(int i=0;i<lenght;i++)
            {
                if(list.get(i) < 0)
                    negativeNumCount++;
                if(list.get(i) > 0)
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
