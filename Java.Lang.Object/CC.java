package d;

public class CC {

	private Object[] elements;
	private int size = 0;
	private int sizeC = 0;
	private int capacity = 10;
	private Class<?>[] classes = new Class<?>[capacity]; 
	
	
	public CC() {
		this.elements = new Object[capacity];
	}
	
	public void addBlackList(Class<?> c) {
		if((sizeC+1)>capacity) {
			int newCapacity = elements.length*2;
			Class<?>[] newC = new Class<?>[newCapacity];
			System.arraycopy(classes, 0, newC, 0, sizeC);
			this.elements = newC;
		}
		
		classes[sizeC++] = c;
		
		System.out.println("Element added to blackList");
		
	}
	
	public void removeBlackList(Class<?> c) {
		for(int i=0;i<sizeC;i++) {
			if(classes[i].equals(c)) {
				sizeC--;
				classes[i] = null;
				System.out.println("Element removed from blackList");
				return;
			}
		}
		
		System.out.println("Element not found in blackList");
		
	}
	
	public void checkIfBlackList(Object element) {
		for(Class<?> clas: classes) {
			if(element.getClass().equals(clas)) {
				System.out.println("The class of this element is on black list");
			}
		}
	}
	
	public void push(Object element) {
		
		for(Class<?> clas: classes) {
			if(element.getClass().equals(clas)) {
				System.out.println("The class of this element is on black list");
				throw new IllegalStateException();
			}
		}
		
		if((size+1)>capacity) {
			int newCapacity = elements.length*2;
			Object[] newElements = new Object[newCapacity];
			System.arraycopy(elements, 0, newElements, 0, size);
			this.elements = newElements;
		}
		
		elements[size++] = element;
		System.out.println("Element added to container");
	}
	
	
	public Object pop() {
		if(elements.length==0) {
			System.out.println("Array is empty");
			throw new IllegalStateException();
		}
		size--;
		Object element  = elements[size];
		elements[size]= null;
		
		System.out.println("Element removed from container");
		return element;
		
	}
	
	public Object peek() {
		if(elements.length==0) {
			System.out.println("Array is empty");
			throw new IllegalStateException();
		}
		
		System.out.println("Element peeked from container");
		return elements[size-1];
		
	}
	
}
