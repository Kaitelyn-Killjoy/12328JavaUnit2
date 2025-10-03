package Unit2;
import java.util.*;
public class partA {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        for(int i=0;i<3;i++)
        {
            System.out.println("Enter the element at index: "+i);
            int num = sc.nextInt();
            list.add(num); // autoboxing - int into integer
        }

        int sum = 0;
        for(Integer ele : list)
        {
            sum += ele; // unboxing - Object(Integer) - int
        }
        System.out.println("Sum = "+sum);
    }
    
}
