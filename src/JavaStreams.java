import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.testng.Assert;
import org.testng.annotations.Test;






public class JavaStreams {
//count the number of names starting alphabet a in the list 
//@Test	
	public void streams()
	{
		ArrayList <String> names = new ArrayList<String>();
		names.add("Abhijeet");
		names.add("ram");
		names.add("xyz");
		names.add("agdj");
		names.add("ewywe");
		int count=0;
		for (int i=0; i<names.size();i++)
		{
			String actual=names.get(i);
			if(actual.startsWith("A"))
					{ 
				count++;
					}
		}
	System.out.println(count);
	}	
	
	//@Test
	public void streamfilter()
	{
		ArrayList <String> names = new ArrayList<String>();
		names.add("Abhijeet");
		names.add("ram");
		names.add("xyz");
		names.add("agdj");
		names.add("ewywe");
		//there  is no life  for immediate op if there is no terminal op
		//terminal operation will execute only if there is only inter op(filter) returns true
		//we can create stream 
		// how to use filter in the Stream API 
	Long c=	names.stream().filter(s->s.startsWith("A")).count();
	System.out.println(c);
	Long d= Stream.of("Abhijeet","ram","xyz","agdj","ewywe").filter(s->
	{
		s.startsWith("A");
		return true;
	}).count();
	System.out.println(d);
	
	//print all the names  of ArrayList 
	//names.stream().a.forEach(s->System.out.println(s));
	names.stream().filter(s->s.length()>4).limit(1).forEach(s->System.out.println(s));
	
	}
	@Test
	//print the names with the last name as "a' with uppercase
	public void streamMap()//manipulate the names
	{

		ArrayList <String> names = new ArrayList<String>();
		names.add("towel");
		names.add("rasha");
		names.add("man");
		
		Stream.of("Abhijeet","ram","xyz","agdj","ewywe", "akshaya").filter(s->s.endsWith("a")).map(s->s.toUpperCase()).forEach(s->System.out.println(s));
	//print the names with the first name as "a" with the uppercase and sorted
		List<String> names1 =Arrays.asList("Adbhijeet","ram","xyz","agdj","ewywe", "akshaya");
				names1.stream().filter(s->s.startsWith("A")).sorted().map(s->s.toUpperCase()).forEach(s->System.out.println(s));
	//concatenate/merging 2 strings 
				Stream<String> newStream=Stream.concat(names.stream(), names1.stream());
				//newStream.sorted().forEach(s->System.out.println(s));
				boolean flag = newStream.anyMatch(s->s.equalsIgnoreCase("abhijeet"));
			System.out.println(flag);
				Assert.assertTrue(flag);
				
	}
	
	@Test
	//collect the names in the list 
	public void streamCollect()
	{
		List<String> ls=Stream.of("Abhijeet","ram","xyz","agdj","ewywe", "akshaya").filter(s->s.endsWith("a")).map(s->s.toUpperCase()).collect(Collectors.toList());
		System.out.println(ls);
	//
		List<Integer>values=Arrays.asList(2,3,4,5,6,7,8,10);
		//sort the array and find the 3rd indx(1.3.5.7.9)
		//provide  the unique number from this array
		//values.stream().distinct().forEach(s->System.out.println(s));//find the unique number from the array
		List <Integer> li = values.stream().distinct().sorted().collect(Collectors.toList());
		System.out.println(li.get(2));
	}
	
}