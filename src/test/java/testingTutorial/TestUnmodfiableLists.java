package testingTutorial;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class TestUnmodfiableLists {
    @Test
    void unmodifiableList_throwsExceptionOnAdd() {

        List<Student> originalList = new ArrayList<>();
        originalList.add(new Student(202, "Bob", "Brown"));
        originalList.add(new Student(203, "Charlie", "Davis"));


        List<Student> unmodifiableList = Collections.unmodifiableList(originalList);


        assertThrows(UnsupportedOperationException.class,
                () -> unmodifiableList.add(new Student(204, "Diana", "Evans")),
                "不可修改列表的 add() 方法应抛出 UnsupportedOperationException");
    }


    @Test
    void unmodifiableList_supportsIteration() {

        List<Lecturer> originalList = new ArrayList<>();
        originalList.add(new Lecturer(101, "Alice", "Smith"));
        originalList.add(new Lecturer(102, "Frank", "Green"));
        List<Lecturer> unmodifiableList = Collections.unmodifiableList(originalList);


        assertTrue(unmodifiableList instanceof Iterable, "不可修改列表应实现 Iterable 接口");


        int iterationCount = 0;
        for (Lecturer lect : unmodifiableList) {
            assertNotNull(lect, "迭代的 Lecturer 对象不应为 null");
            iterationCount++;
        }
        assertEquals(2, iterationCount, "迭代应遍历到原始列表的所有元素（共 2 个）");
    }
	
}
