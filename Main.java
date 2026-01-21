import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.io.File;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        System.out.println("Example 1: Demo");
        Demo D1 = new Demo();   
        System.out.println(D1 + "\n"); 
        System.out.println(D1.display() + "\n"); 


        System.out.println("\n\nExample 2: Arraylist of Objects");
        Scanner input = new Scanner(System.in);

        //File IO & Exception Handling
        //ArrayList of Person Type
        //Creating your own exception 

        ArrayList<Person> people = new ArrayList<>();

        //The following try block is reading the file 'people.txt' 
        //and adding people to the arraylist        
        Person p1 = new Person();
        try{
            //writing this way int the try block 'handles' the FileNotFoundException
            //File inFile = new File("peoe.txt");
            Scanner scanner = new Scanner(new File("people.txt"));

            String inputLine;
            while (scanner.hasNextLine()){
                inputLine = scanner.nextLine();
                String[] tokens = inputLine.split(",");
                try{
                    int tempAge = Integer.parseInt(tokens[3]);
                    char tempType = tokens[0].toUpperCase().charAt(0);

                    if (tempType != 'P' && tempType != 'T' && tempType != 'E' && tempType != 'S')
                        throw new TypeException(tempType);
                    
                    //add test & throw exception for age (age > 0 and < 110)

                    Person tempP = new Person(tokens[0].charAt(0), tokens[1], tokens[2], tempAge);
                    people.add(tempP);
                    p1 = tempP;
                }
                //add catch for TypeException

                catch(NumberFormatException e){
                    System.out.println("Number format exception: " + e.getMessage());
                }
                catch(ArrayIndexOutOfBoundsException e){
                    System.out.println("Not enough tokens in input file: " + e.getMessage());
                }
                catch(Exception e){
                    System.out.println("Oops...: " + e.getMessage());
                }
            }
            System.out.println("closing scanner");
            scanner.close();
        }
        catch(IOException e){
            System.out.println("Error opening the file: " + e.getMessage());
        }

        //updating p1 (which is referencing the last item in the list)
        p1.setLName("Ralph");

        //creating a new person p2 and reference p3
        Person p2 = new Person('P',"Bubba","Wubba",23);
        Person p3 = p2;
        p2.setLName("Whatevers");
        people.add(p1);
        people.add(p2);
        people.add(p3);
        System.out.println(p2);
        System.out.println(p3);            
            
        System.out.println("\n\nPrinting People");
        for (Person p : people){
            System.out.printf("%-4c %-15s %-15s %5d \n",p.getType(), p.getFName(), p.getLName(), p.getAge());
        }
        
        System.out.println("\n\nPrinting References");
        for (Person p : people){
            System.out.println(p.getFName() + " :: " + p);
        }

        System.out.println("\n\nExample 3: Arrays ");
        int[] arr1 = {1,2,3,4,5,6,7};
        int[] arr2 = arr1.clone();
        int[] arr3 = arr2;
 
        System.out.println("arr1.hashCode()  = " + arr1.hashCode());
        System.out.println("arr2.hashCode()  = " + arr2.hashCode());
        System.out.println("arr3.hashCode()  = " + arr3.hashCode());
        System.out.println("arr1.toString()  = " + arr1.toString()); 
        System.out.println("arr1.getClass()  = " + arr1.getClass());
        System.out.println("Arrays.toString(arr1) = " + Arrays.toString(arr1));


        System.out.println("\n\nExample 4: Arraylists");
        ArrayList <Integer> myList4 = new ArrayList <Integer>(Arrays.asList(5,6,7 ));

        for (int i = 1; i < 4; i++)
            myList4.add(i*10);

        myList4.add(2,-6);
        myList4.remove(5);
        System.out.println(myList4);

        input.close();
    }

}

