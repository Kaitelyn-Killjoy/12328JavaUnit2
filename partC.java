package Unit2;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.*;
public class partC 
{
    static Scanner sc = new Scanner(System.in); 
    public static void main(String args[])
    {
          
        boolean a = true;
        do
        {
            System.out.println("enter the choice: 1 - to add. 2-for for display and  3 - for exit");
            try {
                
            int ch = sc.nextInt();
            sc.nextLine();

            switch(ch)
            {
                case 1:
                addEmployee();
                break;

                case 2:
                display();
                break;

                case 3:
                a=false;
                System.out.println("Program ended.....");
                sc.close();
                break;

                default :
                System.out.println("Enter the valid number ");
            }
                
            } 
            catch (Exception e) 
            {
                System.out.println(e.getMessage());
                sc.nextLine();
            }
        }while(a);
        sc.close();
    }

    public static void addEmployee()
    {
          
        System.out.println("Enter the ID :");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter the name :");
        String name = sc.nextLine();

        System.out.println("Enter the Salary :");
        Double salary = sc.nextDouble();
        sc.nextLine();

        try (BufferedWriter obj = new BufferedWriter(new FileWriter("Employee.txt",true));){
            
            obj.write("Id: "+id+" Name: "+name+" Salary: "+salary+" ");
            obj.newLine();
        } 
        catch (Exception e) 
        {
            System.out.println(e.getMessage());
        }
    }

    public static void display()
    {
        try (BufferedReader obj = new BufferedReader(new FileReader("Employee.txt"));)
        {
            String line;
            while ((line = obj.readLine()) != null) 
            {
                System.out.println(line);
            }
        } 
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
    }
}
