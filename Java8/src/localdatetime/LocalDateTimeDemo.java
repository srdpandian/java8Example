package localdatetime;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class LocalDateTimeDemo {
	public static void main(String[] args) {
		LocalDate ld1 = LocalDate.now();
		LocalDate ld2 =  LocalDate.of(2025, 5, 20);
		
		System.out.println(ld1);
		System.out.println(ld2);
		
		LocalTime lt1 = LocalTime.now();
		LocalTime lt2 =  LocalTime.of(10, 5);
		
		System.out.println(lt1);
		System.out.println(lt2);
	
		LocalDateTime ldt1 = LocalDateTime.now();
		LocalDateTime idt2  = LocalDateTime.of(ld2, lt2);
		
		System.out.println(ldt1);
		System.out.println(idt2);
	}
}
