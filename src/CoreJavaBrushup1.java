import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CoreJavaBrushup1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
			int[] arr2 = {1,2,4,5,6,8,9,10,122};
			
		//2,4,6,8,10
			
              for (int i=0;i<arr2.length;i++)
               {
	             if (arr2[i] % 2 == 0)
              
                 System.out.println(arr2[i]);
	             break;
               }
         
              ArrayList <String> a = new ArrayList<String>();
              //create an object of the class  object.method
            	a.add("rahul");
            	a.add("shetty");
            	a.add("academy");
            	System.out.println(a.get(2));
            	
            	for (int i=0; i<a.size();i++)
            	{ 
            		System.out.println(a.get(i));
            	}
            	System.out.println("**********");
            	for (String val :a )
            	{ 
            		System.out.println(val);
            		           		
            	}
            	//item is present in the Arraylist 
            	System.out.println(a.contains("academy"));
            	String [] name = {"rahul", "shetty","academy"};
                   List <String> nameArrayList = Arrays.asList(name);
        	nameArrayList.contains("academy");
            	}
         
               
	}
	


