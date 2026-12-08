package a;

public class Main {

	public static void main(String[] args) {
		MyLinkedList<Integer> myList = new MyLinkedList<>();

		myList.addFirst(1);
		myList.addLast(3);
		myList.addFirst(4);
		myList.addLast(6);
		myList.addLast(8);
		myList.addLast(10);
		
		System.out.println(myList.size());
		
		System.out.println("--------------");
		
		for(Integer x:myList) {
			System.out.println(x);
		}
		
		System.out.println("---------------");
		
		System.out.println(myList.get(2));
		
		myList.removeFirst();
		
		System.out.println("-------------");
		
		for(Integer x:myList) {
			System.out.println(x);
		}
		
		myList.printStatistics();
		
		
		// 4. Анонимный класс (anonymous class).
		// Класс без имени, который создается и инициализируется «на лету» в одном выражении,
		// чтобы сразу реализовать интерфейс Filter<T> и передать правило фильтрации в метод.
		MyLinkedList<Integer> filteredList =  myList.filter(
			
			new Filter<Integer>(){
				
			public boolean accept(Integer value) {
				
				if(value%2==0) {
					return true;
				}
				return false;
			}
			
		});
		
		System.out.println("Filter: ");
		
		for(Integer x:filteredList) {
			
			System.out.print(x+" ");
		}
		
	}

}
