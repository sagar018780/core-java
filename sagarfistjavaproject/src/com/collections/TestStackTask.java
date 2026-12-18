package com.collections;

import java.util.Stack;

public class TestStackTask {

	public static void main(String[] args) {
		Stack<String> st = new Stack<>();
		
		st.add("java");
		st.add("SQL");
		st.add("HTML");
		System.out.println("before :"+st);
		st.pop();
		System.out.println("after :"+st);

	}

}
