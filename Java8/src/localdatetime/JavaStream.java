package localdatetime;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class JavaStream {
	
	public static void main(String[] args) {
		JavaStream js = new JavaStream();
		String sentence = "Java is fun and Java is powerful";
		Map<String, Long> resp = js.countEachword(sentence);
		resp.forEach((word, count) -> System.out.println(word + " -> " + count));
		
		String str2 = "aaabbdbsmm";
		String str3 = "programming";
 		js.fisrtNonReatChar(str2);
		System.out.println(js.getUniquecharacter(str3));
		System.out.println();
		int a=10;
		int ans = s.calculate(a);
        System.out.println(ans);
        System.out.println(prestring.test("test"));
        
        boolean resultstr = result.test("pandiarajan");
        System.out.println(resultstr);
        
        Long resultCount = js.countWords("hello world");
        System.out.println("count is-->"+resultCount);
        String str4 = "java is amazing soooooper";
        System.out.println(js.highestLengthWord(str4));
        System.out.println(js.highestLengthwordandLength(str4));
        System.out.println(js.usingReduceMethod(str4));
        
		List<Employee> employeeList = Arrays.asList(new Employee("Arjun", "IT", 90000),
				new Employee("Priya", "HR", 75000), new Employee("John", "IT", 85000),
				new Employee("Meena", "Finance", 92000), new Employee("Ravi", "HR", 65000),
				new Employee("Karan", "Finance", 88000));
	}
	
	public Map<String, Long> countEachword(String inputStr){
		String[] words = inputStr.split("\\s+");
		Map<String, Long> wordCount = Arrays.stream(words)
				.collect(Collectors.groupingBy(String::toLowerCase, Collectors.counting()));
		
		
		return wordCount;
		
	}
	public static long countWords(String str) {
		Long count = Arrays.stream(str.split(" ")).collect(Collectors.counting());
		return count;
	}
	public static String highestLengthWord(String str) {
		String word = Arrays.stream(str.split(" ")).max(Comparator.comparingInt(String::length)).orElse("no string");
				
		return word;
	}
	public static String highestLengthwordandLength(String str) {
		
		Map.Entry<String, Integer> result = Arrays.stream(str.split(" "))
				.collect(Collectors.collectingAndThen(Collectors.toMap(w -> w, String::length, (a,b) -> a), map -> map.entrySet().stream().max(Map.Entry.comparingByValue()).orElse(null)));
		
		return "word:"+result.getKey()+"length:"+result.getValue();
	}
	public String fisrtNonReatChar(String str) {
		
		String charResp = str.chars()
				.mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()))
				.entrySet().stream()
				.filter(e -> e.getValue() == 1)
                .map(e -> e.getKey().toString())
                .collect(Collectors.joining());
				
		return charResp;
		
	}
	public String getUniquecharacter(String str) {
		
		String resp = str.chars()
		        .mapToObj(c -> String.valueOf((char) c))
		        .distinct()
		        .map(String::valueOf)
		        .collect(Collectors.joining());
		return resp;
		
	}
	
	static FunctionalDemo s = (int x) -> x * x;
	
	static Predicate<String> prestring = s -> s.length() > 10;
	
	static Predicate<String> strcontains = s -> s.contains("a");
	
	static Predicate<String> result = prestring.and(strcontains);
	
	public static String usingReduceMethod(String str) {
		
		String result = Arrays.stream(str.split(" ")).reduce((w1 ,w2) -> w1.length() >= w2.length() ? w1 : w2).orElse(null);
		
		return result;
		
	}
}
