
import java.util.Arrays;


public class Main{
    public static void main(String[] args){
        int tab []= new int[10]; //creating and assigning an empty array
        for(int i=0; i<tab.length; i++) // using for loop to fill array 
         tab[i]=i;
            for(int number : tab) // displaying the value by using for-each loop
                System.out.println("tab["+ Arrays.toString(tab) +"]="+ number);
            
    }
}