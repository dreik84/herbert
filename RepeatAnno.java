// Демонстрация использования повторяющихся аннотаций
import java.lang.annotation.*;
import java.lang.reflect.*;


class RepeatAnno {
	
	@MyAnno(str = "First Annotation", val = -1)
	@MyAnno(str = "Second Annotation", val = 100)
	public static void myMeth(String str, int i) {
		
		RepeatAnno ob = new RepeatAnno();

		try {
			Class<?> c = ob.getClass();
			Method m = c.getMethod("myMeth", String.class, int.class);
			
			//Annotation anno = m.getAnnotation(MyRepeatedAnnos.class);
			Annotation[] annos = m.getAnnotationsByType(MyAnno.class);

			for(Annotation a : annos)
				System.out.println(a);

		} catch(NoSuchMethodException e) {
			System.out.println("Method not found");
		}
	}

	public static void main(String[] args) {
		myMeth("test", 10);
	}
}

@Retention(RetentionPolicy.RUNTIME)
@Repeatable(MyRepeatedAnnos.class)
@interface MyAnno {
	String str() default "Test";
	int val() default 9000;
}

@Retention(RetentionPolicy.RUNTIME)
@interface MyRepeatedAnnos {
	MyAnno[] value();
}


