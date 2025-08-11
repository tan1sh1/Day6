import java.util.ArrayList;
import java.util.LinkedList;
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.ArrayDeque;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("Amit");
        students.add("Neha");
        students.add("Ravi");

        System.out.println(students);
        System.out.println(students.get(1));

        LinkedList<String> tasks = new LinkedList<>();
        tasks.add("Write report");
        tasks.add("Email client");
        tasks.addFirst("Attend meeting");

        System.out.println(tasks);

        HashSet<String> countries = new HashSet<>();
        countries.add("India");
        countries.add("USA");
        countries.add("India");

        System.out.println(countries);


        class HashCodeEqualsExample {
            public static void main(String[] args) {
                HashSet<Employee> employees = new HashSet<>();
                employees.add(new Employee("Amit", 101));
                employees.add(new Employee("Amit", 101)); // duplicate logically
                System.out.println(employees.size()); // 1 (duplicate avoided)
            }
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(30);
        pq.add(10);
        pq.add(20);
        while(!pq.isEmpty()) {
            System.out.println(pq.poll());
        }
        ArrayDeque<String> dq = new ArrayDeque<>();
        dq.add("First");
        dq.addLast("Second");
        dq.addFirst("Zero");
        System.out.println(dq);

        HashMap<Integer, String> map = new HashMap<>();
        map.put(101, "Amit");
        map.put(102, "Neha");
        map.put(103, "Ravi");
        System.out.println(map.get(102));


    }
}