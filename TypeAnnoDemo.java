// Демонстрация исплользования нескольких аннотаций типов
import java.lang.annotation.*;
import java.lang.reflect.*;

class TypeAnnoDemo<@What(description = "Обобщенный тип данных") T> {
	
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


