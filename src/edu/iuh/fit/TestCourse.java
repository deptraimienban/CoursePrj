package edu.iuh.fit;

import java.util.Scanner;

/**
 * Lớp test chương trình CourseList
 */
public class TestCourse {
    private static Scanner sc = new Scanner(System.in);

    private static void printCourses(Course[] list) {
        if (list == null || list.length == 0) {
            System.out.println("No course found!");
            return;
        }
        System.out.printf("%-10s %-20s %-6s %-15s%n", "ID", "Title", "Credit", "Department");
        for (Course c : list) {
            System.out.println(c);
        }
    }

    private static void initData(CourseList cl) {
        cl.addCourse(new Course("C01", "Java Programming", 3, "IT"));
        cl.addCourse(new Course("C02", "Database Systems", 4, "IT"));
        cl.addCourse(new Course("C03", "Marketing 101", 2, "Business"));
        cl.addCourse(new Course("C04", "Accounting", 3, "Business"));
    }

    public static void main(String[] args) {
        CourseList cl = new CourseList(10);
        initData(cl);

        int choice;
        do {
            System.out.println("\n--- COURSE MANAGEMENT MENU ---");
            System.out.println("1. Show all courses");
            System.out.println("2. Add course");
            System.out.println("3. Remove course");
            System.out.println("4. Search course by ID");
            System.out.println("5. Search courses by title");
            System.out.println("6. Search courses by department");
            System.out.println("7. Sort courses by title");
            System.out.println("8. Find courses with max credit");
            System.out.println("9. Find department with most courses");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    printCourses(cl.getCourses());
                    break;
                case 2:
                    try {
                        System.out.print("Enter ID: ");
                        String id = sc.nextLine();
                        System.out.print("Enter Title: ");
                        String title = sc.nextLine();
                        System.out.print("Enter Credit: ");
                        int credit = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Department: ");
                        String dept = sc.nextLine();
                        cl.addCourse(new Course(id, title, credit, dept));
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 3:
                    System.out.print("Enter ID to remove: ");
                    String idRemove = sc.nextLine();
                    cl.removeCourse(idRemove);
                    break;
                case 4:
                    System.out.print("Enter ID to search: ");
                    String idSearch = sc.nextLine();
                    Course c = cl.searchCourseById(idSearch);
                    if (c != null) {
                        System.out.printf("%-10s %-20s %-6s %-15s%n", "ID", "Title", "Credit", "Department");
                        System.out.println(c);
                    } else {
                        System.out.println("Not found!");
                    }
                    break;
                case 5:
                    System.out.print("Enter title keyword: ");
                    String keyword = sc.nextLine();
                    printCourses(cl.searchCourseByTitle(keyword));
                    break;
                case 6:
                    System.out.print("Enter department: ");
                    String dept = sc.nextLine();
                    printCourses(cl.searchCourseByDepartment(dept));
                    break;
                case 7:
                    printCourses(cl.sortCourses());
                    break;
                case 8:
                    printCourses(cl.findMaxCreditCourses());
                    break;
                case 9:
                    System.out.println("Department with most courses: " + cl.findDepartmentWithMostCourses());
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }
}
