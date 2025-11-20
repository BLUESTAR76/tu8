package testingTutorial;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.*;

public class TestEqualsAndHashcode {
    @Test
    void lecturer_breaksEqualsHashCodeContract() {

        Lecturer lect1 = new Lecturer(101, "Alice", "Smith"); // name=Smith
        Lecturer lect2 = new Lecturer(101, "Alice", "Jones");  // name=Jones（仅 name 不同）


        assertTrue(lect1.equals(lect2), "Lecturer 应基于 id 和 firstName 判断相等，当前对象应相等");


        assertEquals(lect1.hashCode(), lect2.hashCode(), "相等的 Lecturer 对象应具有相同 hashCode");
    }


    @Test
    void student_followsEqualsHashCodeContract() {

        Student std1 = new Student(202, "Bob", "Brown");
        Student std2 = new Student(202, "Bob", "Brown");


        assertTrue(std1.equals(std2), "相同字段的 Student 对象应相等");


        assertEquals(std1.hashCode(), std2.hashCode(), "相等的 Student 对象应具有相同 hashCode");


        Student std3 = new Student(202, "Bob", "Wilson");
        assertFalse(std1.equals(std3), "name 不同的 Student 对象应不相等");
    }
}
