// Демонстрация исплользования нескольких аннотаций типов
import java.lang.annotation.*;
import java.lang.reflect.*;

class TypeAnnoDemo<@What(description = "Обобщенный тип данных") T> {

	public @Unique TypeAnnoDemo() {}

	@TypeAnno String str;

	@EmptyOK String test;

	public int f(@TypeAnno TypeAnnoDemo<T> this, int x) {
		return 10;
	}

	public @TypeAnno Integer f2(int j, int k) {
		return j + k;
	}

	public @Recommended Integer f3(String str) {
		return str.length() / 2;
	}

	// TODO
	
	public static void main(String[] args) {
		// TODO
	}
}

@Target(ElementType.TYPE_USE)
@interface TypeAnno {}

@Target(ElementType.TYPE_USE)
@interface NotZeroLen {}

@Target(ElementType.TYPE_USE)
@interface Unique {}

@Target(ElementType.TYPE_USE)
@interface MaxLen {
	int value();
}

@Target(ElementType.TYPE_PARAMETER)
@interface What {
	String description();
}

@Target(ElementType.FIELD)
@interface EmptyOK {}

@Target(ElementType.METHOD)
@interface Recommended {}


