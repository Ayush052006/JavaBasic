import java.util.*;
import java.util.stream.Collectors;

public class HelloWorld {
    public static void main(String[] args) {
     List <String>  s  = Arrays.asList("Hello", "World");
     List <Character> ch =  s.stream().flatMap(a->a.chars().mapToObj(c->(char)c)).collect(Collectors.toList());
        System.out.println(ch);
    }
}
