import java.util.*;
import java.util.stream.*;

class Employee {
    int id;
    String name;
    String dept;
    int salary;
    List<String> skills;

    Employee(int id, String name, String dept, int salary, List<String> skills) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.salary = salary;
        this.skills = skills;
    }

    @Override
    public String toString() {
        return name + " | " + dept + " | " + salary;
    }
}

public class Assignment4 {

    public static void main(String[] args) {

        List<Employee> employees = List.of(
                new Employee(1, "Aman", "IT", 70000, List.of("Java", "Spring")),
                new Employee(2, "Ravi", "HR", 40000, List.of("Recruitment")),
                new Employee(3, "Neha", "IT", 90000, List.of("Java", "Docker")),
                new Employee(4, "Pooja", "Finance", 60000, List.of("Excel", "Accounts")),
                new Employee(5, "Aman", "IT", 70000, List.of("Java", "Spring"))
        );

        // Task 1: Filter salary > 60000
        List<Employee> highSalary = employees.stream()
                .filter(e -> e.salary > 60000)
                .collect(Collectors.toList());

        System.out.println("Task 1: " + highSalary);


        // Task 2: Map - only names
        List<String> names = employees.stream()
                .map(e -> e.name)
                .collect(Collectors.toList());

        System.out.println("Task 2: " + names);


        // Task 3: Distinct names
        List<String> uniqueNames = employees.stream()
                .map(e -> e.name)
                .distinct()
                .collect(Collectors.toList());
        System.out.println("Task 3: " + uniqueNames);


        // Task 4: Sort by salary descending
        List<Employee> sortedBySalaryDesc = employees.stream()
                .sorted(Comparator.comparingInt((Employee e) -> e.salary).reversed())
                .collect(Collectors.toList());

        System.out.println("Task 4: " + sortedBySalaryDesc);


        // Task 5: 2nd and 3rd highest paid
        List<Employee> secondAndThirdHighest = employees.stream()
                .sorted(Comparator.comparingInt((Employee e) -> e.salary).reversed())
                .skip(1)
                .limit(2)
                .collect(Collectors.toList());

        System.out.println("Task 5: " + secondAndThirdHighest);


        // Task 6: flatMap – unique skills
        Set<String> uniqueSkills = employees.stream()
                .flatMap(e -> e.skills.stream())
                .collect(Collectors.toSet());

        System.out.println("Task 6: " + uniqueSkills);


        // Task 7: Reduce – total salary
        int totalSalary = employees.stream()
                .map(e -> e.salary)
                .reduce(0, (a, b) -> a + b);

        System.out.println("Task 7: " + totalSalary);


        // Task 8: Average salary using map + reduce + count
        int totalForAvg = employees.stream()
                .map(e -> e.salary)
                .reduce(0, (a, b) -> a + b);

        long count = employees.stream().count();

        double averageSalary = count == 0 ? 0.0 : (double) totalForAvg / count;

        System.out.println("Task 8: " + averageSalary);


        // Task 9: groupingBy department
        Map<String, List<Employee>> byDept = employees.stream()
                .collect(Collectors.groupingBy(e -> e.dept));

        System.out.println("Task 9: " + byDept);


        // Task 10: highest paid in each department
        Map<String, Employee> highestPaidByDept = employees.stream()
                .collect(Collectors.groupingBy(
                        e -> e.dept,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparingInt(e -> e.salary)),
                                opt -> opt.orElse(null)
                        )
                ));

        System.out.println("Task 10: " + highestPaidByDept);



        // Task 11: Top skilled high earners (single pipeline)
        List<String> top3Skills = employees.stream()
                .filter(e -> "IT".equals(e.dept))
                .filter(e -> e.salary > 60000)
                .flatMap(e -> e.skills.stream())
                .distinct()
                .sorted()
                .limit(3)
                .collect(Collectors.toList());

        System.out.println("Task 11: " + top3Skills);



        // Task 12: Department Salary Report
        Map<String, Map<String, Double>> deptReport = employees.stream()
                .collect(Collectors.groupingBy(
                        e -> e.dept,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> {
                                    int sum = list.stream()
                                            .map(x -> x.salary)
                                            .reduce(0, (a, b) -> a + b);
                                    long c = list.stream().count();
                                    double avg = c == 0 ? 0.0 : (double) sum / c;

                                    Map<String, Double> inner = new HashMap<>();
                                    inner.put("total", (double) sum);
                                    inner.put("average", avg);
                                    inner.put("count", (double) c);
                                    return inner;
                                }
                        )
                ));

        System.out.println("Task 12: " + deptReport);
    }
}
