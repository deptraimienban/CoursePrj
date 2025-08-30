package edu.iuh.fit;

import java.util.*;

/**
 * Lớp quản lý danh sách các khóa học
 */
public class CourseList {
    private Course[] courses;
    private int count;

    public CourseList(int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Length of the array must be greater than 0");
        }
        courses = new Course[size];
        count = 0;
    }

    public Course[] getCourses() {
        return Arrays.copyOf(courses, count);
    }

    public boolean addCourse(Course c) {
        if (exists(c)) {
            System.out.println("Course with ID " + c.getId() + " already exists!");
            return false;
        }
        if (count >= courses.length) {
            System.out.println("Course list is full!");
            return false;
        }
        courses[count++] = c;
        return true;
    }

    public boolean exists(Course c) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId().equalsIgnoreCase(c.getId())) {
                return true;
            }
        }
        return false;
    }

    public boolean removeCourse(String id) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId().equalsIgnoreCase(id)) {
                for (int j = i; j < count - 1; j++) {
                    courses[j] = courses[j + 1];
                }
                courses[--count] = null;
                return true;
            }
        }
        System.out.println("Course with ID " + id + " not found!");
        return false;
    }

    public Course searchCourseById(String id) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId().equalsIgnoreCase(id)) {
                return courses[i];
            }
        }
        return null;
    }

    public Course[] searchCourseByTitle(String keyword) {
        List<Course> result = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            if (courses[i].getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(courses[i]);
            }
        }
        return result.isEmpty() ? null : result.toArray(new Course[0]);
    }

    public Course[] searchCourseByDepartment(String dept) {
        List<Course> result = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            if (courses[i].getDepartment().equalsIgnoreCase(dept)) {
                result.add(courses[i]);
            }
        }
        return result.isEmpty() ? null : result.toArray(new Course[0]);
    }

    public Course[] sortCourses() {
        Course[] sorted = getCourses();
        Arrays.sort(sorted, Comparator.comparing(Course::getTitle));
        return sorted;
    }

    public Course[] findMaxCreditCourses() {
        if (count == 0) return null;
        int maxCredit = Arrays.stream(getCourses())
                              .mapToInt(Course::getCredit)
                              .max().orElse(0);
        return Arrays.stream(getCourses())
                     .filter(c -> c.getCredit() == maxCredit)
                     .toArray(Course[]::new);
    }

    public String findDepartmentWithMostCourses() {
        if (count == 0) return null;
        Map<String, Integer> map = new HashMap<>();
        for (int i = 0; i < count; i++) {
            map.put(courses[i].getDepartment(), map.getOrDefault(courses[i].getDepartment(), 0) + 1);
        }
        return Collections.max(map.entrySet(), Map.Entry.comparingByValue()).getKey();
    }
}
