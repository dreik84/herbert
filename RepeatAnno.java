// Демонстрация использования повторяющихся аннотаций
import java.lang.annotation.*;
import java.lang.reflect.*;


class RepeatAnno {
	
	// TODO

	public static void main(String[] args) {
		// TODO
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


