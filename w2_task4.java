import java.util.*;
import java.util.stream.*;

class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    String getName() {
        return name;
    }

    static boolean isOlderThanLimit(Person p, int limit) {
        return p.age > limit;
    }
}

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        List<Person> persons = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            persons.add(new Person(sc.next(), sc.nextInt()));
        }

        int ageLimit = sc.nextInt();

        System.out.println(
                persons.stream()
                        .map(Person::getName)
                        .sorted()
                        .collect(Collectors.joining(" "))
        );

        System.out.println(
                persons.stream()
                        .filter(p -> Person.isOlderThanLimit(p, ageLimit))
                        .map(Person::getName)
                        .collect(Collectors.joining(" "))
        );

        System.out.println(
                persons.stream()
                        .map(Person::getName)
                        .map(String::toUpperCase)
                        .collect(Collectors.joining(" "))
        );
    }
}
