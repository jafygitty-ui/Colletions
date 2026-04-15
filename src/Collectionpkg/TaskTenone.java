package Collectionpkg;

import java.util.*;

public class TaskTenone {
    public static void main(String[] args) {
        ArrayList<TaskTen> library = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        // 1. Add new TaskTens
        library.add(new TaskTen(101, "Java Programming", "James Gosling"));
        library.add(new TaskTen(105, "Clean Code", "Robert Martin"));
        library.add(new TaskTen(103, "Python Basics", "Guido van Rossum"));

        System.out.println("--- Library Management System ---");

        // 2. Display all TaskTens
        System.out.println("\nAll TaskTens:");
        library.forEach(System.out::println);

        // 3. Search TaskTen by title
        System.out.print("\nEnter title to search: ");
        String searchTitle = sc.nextLine();
        boolean found = false;
        for (TaskTen b : library) {
            if (b.title.equalsIgnoreCase(searchTitle)) {
                System.out.println("TaskTen Found: " + b);
                found = true;
                break;
            }
        }
        if (!found) System.out.println("TaskTen not found.");

        // 4. Remove TaskTen by ID
        System.out.print("\nEnter TaskTen ID to remove: ");
        int removeId = sc.nextInt();
        // Using removeIf (Modern Java)
        boolean removed = library.removeIf(b -> b.id == removeId);
        System.out.println(removed ? "TaskTen removed successfully." : "ID not found.");

        // 5. Sort TaskTens by title
        library.sort((b1, b2) -> b1.title.compareTo(b2.title));
        System.out.println("\nTaskTens Sorted by Title:");
        library.forEach(System.out::println);
        
        sc.close();
    }
}
