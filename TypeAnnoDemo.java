// Демонстрация исплользования нескольких аннотаций типов
import java.lang.annotation.*;
import java.lang.reflect.*;


@Target(ElementType.TYPE_USE)
@interface TypeAnno {}

@Target(ElementType.TYPE_USE)
@interface NotZeroLen {}

@Target(ElementType.TYPE_USE)
@interface Unique {}


