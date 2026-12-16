package com.collections;

import java.util.Stack;

public class TestStackDemo {

	public static void main(String[] args) {
		Stack<String> st = new Stack<>();
		st.push("luffy");
		st.push("zoro");
		st.push("sanji");
		st.push("shanks");

		System.out.println(st.empty());

//		Looks at the object at the top of this stack without removing it from the stack.
		System.out.println(st.peek());

//		Removes the object at the top of this stack 
//		and returns that object as the value of this function.
		System.out.println(st.pop());

//		Returns the 1-based position where an object is on this stack.
		System.out.println(st.search("zoro"));

	}

}
