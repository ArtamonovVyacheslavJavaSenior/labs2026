package com.example.helloworld.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class CollectionController {

    private List<String> arrayList;
    private Map<Integer, String> hashMap;

    @GetMapping("/update-array")
    public String updateArrayList(@RequestParam(name = "s") String s) {
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(s);
        return "Добавлено в ArrayList: \"" + s + "\" (всего элементов: " + arrayList.size() + ")";
    }

    @GetMapping("/show-array")
    public String showArrayList() {
        if (arrayList == null || arrayList.isEmpty()) {
            return "ArrayList пуст";
        }
        return "ArrayList: " + arrayList;
    }

    @GetMapping("/update-map")
    public String updateHashMap(@RequestParam(name = "s") String s) {
        if (hashMap == null) {
            hashMap = new HashMap<>();
        }
        int key = hashMap.size();
        hashMap.put(key, s);
        return "Добавлено в HashMap: [" + key + " -> \"" + s + "\"] (всего элементов: " + hashMap.size() + ")";
    }

    @GetMapping("/show-map")
    public String showHashMap() {
        if (hashMap == null || hashMap.isEmpty()) {
            return "HashMap пуст";
        }
        return "HashMap: " + hashMap;
    }

    @GetMapping("/show-all-lenght")
    public String showAllLenght() {
        int listSize = (arrayList == null) ? 0 : arrayList.size();
        int mapSize = (hashMap == null) ? 0 : hashMap.size();
        return "Количество элементов: ArrayList = " + listSize + ", HashMap = " + mapSize;
    }
}
