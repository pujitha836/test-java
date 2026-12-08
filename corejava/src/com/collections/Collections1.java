package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class Collections1 {

	public static void main(String[] args) {
		Collection<Integer> c1 = new ArrayList<>();
		c1.add(10);
		c1.add(20);
		System.out.println(c1);

		Collection<String> c2 = new ArrayList<>();
		c2.add("Pujitha");
		c2.add("Yamini");
		System.out.println(c2);

		Collection<Object> c3 = new ArrayList<>();
		c3.addAll(c1);
		c3.addAll(c2);
		System.out.println(c3);
		c3.remove(10);
		System.out.println(c3);
		c3.removeAll(c1);
		System.out.println(c3);
		c3.clear();
		System.out.println(c3);

	}

}
