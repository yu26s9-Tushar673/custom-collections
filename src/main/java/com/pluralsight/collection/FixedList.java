package com.pluralsight.collection;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FixedList <T>{
    private List<T> items;
    private int maxSize;

    static void main() {
        FixedList<Integer> numbers = new FixedList<>(3);
        numbers.add(10);
        numbers.add(3);
        numbers.add(92);
        numbers.add(43); // this line should fail
        System.out.println(numbers.getItems().size());
        FixedList<LocalDate> dates = new FixedList<>(2);
        dates.add(LocalDate.now());
        dates.add(LocalDate.now());
    }


    public FixedList(int maxSize) {
        this.maxSize = maxSize;
        this.items = new ArrayList<>();
    }

    public void add(T item) {
        if (items.size() < maxSize){
            items.add(item);
            System.out.println("Item Added.");
        } else {
            System.out.println("List is Full, Cannot add Item.");
        }
    }

    public List<T> getItems() {
        return items;
    }
}
