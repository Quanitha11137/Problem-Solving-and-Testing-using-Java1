import java.util.*;
import java.time.*;
import java.util.stream.*;

class Event {
    String name;
    LocalDate date;

    Event(String name, LocalDate date) {
        this.name = name;
        this.date = date;
    }
}

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        List<Event> events = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String name = sc.next();
            String dateStr = sc.next();
            events.add(new Event(name, LocalDate.parse(dateStr)));
        }

        int month = sc.nextInt();

        List<Event> sortedEvents = events.stream()
                .sorted(Comparator.comparing(e -> e.date))
                .collect(Collectors.toList());

        System.out.println(
                sortedEvents.stream()
                        .map(e -> e.name)
                        .collect(Collectors.joining(" "))
        );

        Event earliest = sortedEvents.get(0);
        Event latest = sortedEvents.get(sortedEvents.size() - 1);

        System.out.println(earliest.name);

        System.out.println(
                sortedEvents.stream()
                        .filter(e -> e.date.getMonthValue() == month)
                        .map(e -> e.name)
                        .
