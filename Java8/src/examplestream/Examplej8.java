package examplestream;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class Examplej8 {
	
	
	
	
	
	public static void main(String args[]) {
		Examplej8 ex = new Examplej8();
		
		
		long count = Stream.of("dog","cat").count();
		System.out.println(count);
		
		Optional<String> minName = Stream.of("deer","horse","pig")
									.min((n1 , n2) -> n1.length() - n2.length());
		minName.ifPresent(System.out::println);
		
		Optional<Integer> maxInt = Stream.of(1,3,6,7,23,12,20).max( (n1,n2)-> n1 - n2);
		maxInt.ifPresent(System.out::println);
		
		Optional<String> any = Stream.of("deer","horse","pig").findAny();
		Optional<String> first = Stream.of("deer","horse","pig").findFirst();
		any.ifPresent(System.out::println);
		first.ifPresent(System.out::println);
		
		List<String> names = Arrays.asList("Alan","Brain","Colin");
		Predicate<String> pre = name -> name.startsWith("A");
		System.out.println(names.stream().anyMatch(pre));
		System.out.println(names.stream().allMatch(pre));
		System.out.println(names.stream().noneMatch(pre));
		
		ex.entrySetDemo();
	}
	
	public void entrySetDemo() {
		
		Map<String,Integer> marks = new HashMap<>();
		marks.put("English", 76);
		marks.put("Science",92);
		marks.put("math", 34);
		for(Map.Entry<String, Integer> entry : marks.entrySet()) {
			System.out.println("Subject  : "+ entry.getKey() + " ,Marks :"+ entry.getValue());
		}
		
	}


}
