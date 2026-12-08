package a;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class MyLinkedList<T> implements Iterable<T> {

	private Node<T> head;
	
	private int size;
	
	
	// 1. Статический вложенный класс (static nested class).
	// Находится внутри MyLinkedList для логической группировки и инкапсуляции,
	// но НЕ привязан к конкретному экземпляру списка и не имеет доступа к его нестатическим полям (например, head).
	private static class Node<T>{
		 Node<T> nextNode;
		 T value;
		
		public Node(T value){
			this.value=value;
		}
		
	}
	
	
	
	// 2. Внутренний класс (inner class — объявляется без static).
	// Всегда привязан к конкретному объекту внешнего класса MyLinkedList,
	// поэтому напрямую видит его приватные поля (берет ссылку head для обхода списка).
	private class MyIterator implements Iterator<T>{

		private Node<T> current = head;
		
		@Override
		public boolean hasNext() {
			if(current!=null) {
				return true;
			}
			return false;
		}

		@Override
		public T next() {
			if(!hasNext()) {
				throw new NoSuchElementException();
			}else {
				T value = current.value;
				current = current.nextNode;
				return value;
			}

		}
		
	}
	
	
	public MyLinkedList<T> filter(Filter<T> f) {
	 MyLinkedList<T> result = new MyLinkedList<>();
	 
	 for(T item: this) {
		 if(f.accept(item)==true) {
			 result.addLast(item);
		 }
	 }
	 
	 return result;
	 
	}
	
	public void printStatistics() {
		
		
		// 3. Локальный класс (local class).
		// Объявляется прямо внутри тела метода, виден только в его пределах
		// и используется для решения одной конкретной задачи внутри этого метода.
		 class Stats {
			 
			 Node<T> current = head;
			 
			 public String getStats() { 
					int counter = 0;
					while(current!=null) {
						current = current.nextNode;
						counter++;
					} 
					return "Objects in list: "+counter;
			 }
		}
		 
		 Stats stats = new Stats();
		 
		 System.out.println(stats.getStats());
		
	}
	
	public void addFirst(T value) {
		Node<T> newNode = new Node<>(value);
		newNode.nextNode = head;
		head = newNode;
		size++;	
		
		System.out.println("Added!");
	}
	
	public void addLast(T value) {
		
		if(head==null) {
		
			addFirst(value);
			size++;
		}else {
			
			Node<T> current = head;
			
			while(current.nextNode!=null) {
				current=current.nextNode;
			}
			
			current.nextNode = new Node<T>(value);
			size++;
			
			System.out.println("Added");
		}
         		
	}
	
	public int size() {
		return size;
	}
	
	public T get(int index){
		
		Node<T> current = head;
		
		if(index>=size) {
			System.err.println("Invalid index!");
		}
		else {
		for(int i=0; i<index; i++) {
			current = current.nextNode;
		}
		
		
		
		}
		
		return current.value;
	}
	
	public T removeFirst() {
		if(head==null) {
			throw new NoSuchElementException();
		}else {
			
			T removedValue = head.value;
			head = head.nextNode;	
			size--;
		
			return removedValue;	
		}
		
	}
	
	
	
	@Override
	public Iterator<T> iterator() {
		// TODO Auto-generated method stub
		return new MyIterator();
	}
	
}
