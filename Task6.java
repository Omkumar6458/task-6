import java.util.*;
import java.util.stream.Collectors;

public class Task6 {
  public static void main(String[] args) {

    Scanner scn = new Scanner(System.in);

    /*LOGIC 
  :  1. FIRST  FIND NUMBER OF SUB-ARRAY CAN BE OCCURED WITH GIVEN INTEGER n:  SO --> n * (n + 1) / 2
     * 
     * 
     * 
     * Eg : N: 2
     *    2^N: 4  i.e: 0112 --> there is 4 diffreent subArray sum : 0,1,1,2  
     *    
     *    As there is only 2 element hence subArray will : 3 , take max of these sub array : Here 2. ---> (2 : 1+1 ) Array[0]= 1, Array[1]= 1 
     * 
     *
     * 
     * 
     * 
     * 
     *

     ArrayList<Integer> list = new ArrayList<>();

     ArrayList<Object> result = new ArrayList<>();

       System.out.println("Enter N");
       int n = scn.nextInt();
      
        int limit = (int) Math.pow(2, n);



        System.out.println("enter elements ");

        for(int i=0;i<limit;i++)
        {
          int value = scn.nextInt();
          list.add(value);   // eg: it take a[0]=0 , a[1]=1, a[2]=1, a[3]=2;
        }

        // find max value:
        int max1 = Collections.max(list);


        System.out.println("MAX"+max1);
         
        for(int i=0;i<limit-2;i++)
        {
          for(int j =1;j<limit-1;j++)
          {
            if(list.get(i)+ list.get(j) == max1)
            {
              result.add( " "+list.get(i) + list.get(j));
            }  
          }
        }

        System.out.println(result);




*/



ArrayList<Integer> list = new ArrayList<>();



 System.out.println("enter T");
 int t = scn.nextInt();

 while( t >0){


   System.out.println("Enter N");
       int n = scn.nextInt();
      
        int limit = (int) Math.pow(2, n);



        System.out.println("enter elements ");

        for(int i=0;i<limit;i++)
        {
          int value = scn.nextInt();
          list.add(value);  
        }


        List<Integer> filter = list.stream().filter( ele -> ele !=0).collect(Collectors.toList());

        // find max of given list after removing element :

       
        if (filter.size() == 1) {
           // result.add(String.valueOf(filter.get(0)));  // return the single number as string
           System.out.println(filter.get(0));
        } else {
            int max = Collections.max(filter);

            for (int i = 0; i < filter.size(); i++) {
                for (int j = i + 1; j <filter.size(); j++) {
                    if (filter.get(i) + filter.get(j) == max) {
                       // result.add("" + filter.get(i) + filter.get(j));  // string form like "11"
                       System.out.println(""+ filter.get(i) +filter.get(j));
                    }
                }
            }
        }

       // System.out.println("Result: " + result.toString());

       
        
       list.clear(); 

     t--;
      }

































       
    







  }
}
