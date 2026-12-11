package com.learning.interview.questions.learning.question.understandingConcepts;

import com.learning.interview.questions.letcode.java.question.RemoveNthNode;

class ListNode {
    int data;
    ListNode next;    
    public ListNode() {
		super();
	}
    ListNode(int data){
    	this.data = data;
        this.next = null;
    }
	ListNode(int data, ListNode next) {
        this.data = data;
        this.next = null;
    }
}

public class MyLinkedList {

	public ListNode head;
	
	// add ListNode at the beginning 
	public void addNodeInBegining(int element) {
		ListNode newNode = ListNode(element);
		newNode.next = head;
		head = newNode;
	}
	
	// add node at the last 
	public void addNodeInTheLast(int element) {
		ListNode newNode = ListNode(element);
		if(head == null) {
			head = newNode;
			return;
		}
		ListNode temp = head;
		while(temp.next != null) {
			temp = temp.next;
		}
		temp.next = newNode;
	}
	
	// add element in nth position
	public void addElementInNthPosition(int element, int position) {
		ListNode newNode = ListNode(element);
		if(position<1) {
			throw new IllegalArgumentException("Invalid Position!!");
		}
		if(position == 1) {
			newNode.next = head;
			head = newNode;
			return;
		}
		ListNode temp = head;
		for(int i = 1; i<position-1; i++) {
			System.out.println("i: "+i);
			if(temp == null) {
				throw new IndexOutOfBoundsException("Position is out of the bound!!");
			}
			temp = temp.next;
		}
		if(temp == null) {
			throw new IndexOutOfBoundsException("Position is out of the bound!!");
		}
		newNode.next = temp.next;
		temp.next = newNode;
	}
	
	// display linkedList
	public void display() {
		ListNode temp = head;
		while(temp!=null) {
			System.out.print(temp.data +" -> ");
			temp = temp.next;
		}
		System.out.print("null");
	}
	
	//remove first node 
	public void removeFirst() {
		if(head!=null) {
			head = head.next;
		}
	}
	
	// remove last 
	public void removeLast() {
		if(head == null) {
			return;
		}
		if(head.next == null) {
			head = null;
			return;
		}
		ListNode temp = head;
		while(temp.next.next != null) {
			temp = temp.next;
		}
		temp.next = null;
	}
	
	// remove element from nth position
	public void remeoveNodeFromNthPosition(int position) {
		if(head == null || position<1) {
			return;
		}
		if(position == 1) {
			head = head.next;
			return;
		}
		ListNode temp = head;
		for(int i = 1; i<position-1; i++) {
			if(temp.next == null) {
				return;
			}
			temp = temp.next;
		}
		if(temp.next!=null) {
			temp.next = temp.next.next;
		}
	}
	
	private static ListNode ListNode(int element) {
		ListNode node = new ListNode(element);
		return node;
	}
	
public  ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode temp = head;
        ListNode temp_1 = head;
        int count = 0;
        while(temp_1!=null) {
        	count = count + 1;
        	temp_1 = temp_1.next;
        }
        System.out.println("Total elements: "+count);
        if(n < 1 || n > count) {
            return head;
        }
        if(n ==  count) {
        	return head.next;
        }
        int position = count - n;
        System.out.println("Position: "+position);
        for(int i = 1; i<position; i++) {
        	System.out.println("value of i: "+i);
        	if(temp == null) {
        		System.out.println("Invalid value of n: "+n);
        	}
        	temp = temp.next;
        }
        temp.next = temp.next.next;
        return head;
    }
	
	public static void main(String[] args) {
		MyLinkedList list = new MyLinkedList();
		list.addNodeInTheLast(1);
		list.addNodeInTheLast(2);
		list.addNodeInTheLast(3);
		list.addNodeInTheLast(4);
		list.addNodeInTheLast(5);		
		list.display();
		ListNode output = list.removeNthFromEnd(list.head, 2);
		list.display();
		
	}
}
