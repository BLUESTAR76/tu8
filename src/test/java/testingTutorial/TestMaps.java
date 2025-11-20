package testingTutorial;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

public class TestMaps {
    @Test
    void identityHashMap_breaksMapContract() {
        IdentityHashMap<Lecturer, String> identityMap = new IdentityHashMap<>();


        Lecturer key1 = new Lecturer(101, "Alice", "Smith");
        Lecturer key2 = new Lecturer(101, "Alice", "Jones");


        identityMap.put(key1, "Operating Systems");


        String course = identityMap.get(key2);
        assertEquals("Operating Systems", course, "IdentityHashMap 未遵循 Map 通用契约（应按 equals 匹配键）");
    }


    @Test
    void hashMap_followsMapContract() {
        HashMap<Lecturer, String> hashMap = new HashMap<>();


        Lecturer key1 = new Lecturer(101, "Alice", "Smith");
        Lecturer key2 = new Lecturer(101, "Alice", "Jones");


        hashMap.put(key1, "Operating Systems");


        String course = hashMap.get(key2);
        assertEquals("Operating Systems", course, "HashMap 应遵循 Map 通用契约（按 equals 匹配键）");
    }

}
