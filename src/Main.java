
public class Main{
    public static void main(String[] args){
        int tab []= {0,1,2,3,4,5,6,7,8,9};
        for(int i=0; i<tab.length; i++){
            for(int number : tab){
                System.out.println("tab["+ i +"]="+ number);
                i++;
            }
        }
        


    }
}