package chapter6.collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TestArrayList2 {

	public static void main(String[] args) {
		ArrayList oldList = new ArrayList();
		oldList.add("hello");
//		oldList.add(2);
		oldList.add("hello");
		
		for(int i=0; i < oldList.size(); i++) {
			String value = (String)oldList.get(i);
			System.out.println(value);
		}
		
		ArrayList<String> newList = new ArrayList<>();
		newList.add("hello");
//		newList.add(1);
		newList.add("World");
		newList.add("Hello");
		
		for (String value : newList) {
			System.out.println(value);
		}
		
		Set<String> mySet = new HashSet<>();
		mySet.add("Java");
		mySet.add("Spring");
		mySet.add("Java"); // 출력시, 중복 제거 됨
		mySet.add("Boot");
		
		System.out.println("enhanced for loop Set");
		for (String value : mySet) {
			System.out.println(value);
		}
		
		List<String> list = new ArrayList<>();
		addValues(list);
		printValues(list);
	}
	
	public static void  addValues(List<String> values) {
		values.add("고길동");
		values.add("둘리");
		values.add("희동이");
	}
	
	public static void printValues(List<String> values) {
		for(String value : values ) {
			System.out.println(value);
		}//for
	}
	
}
