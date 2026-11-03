import java.util.ArrayDeque;
import java.util.Queue;

public class strangeCola {

	private int colaCount;
	private Queue<String> queue = new ArrayDeque<>();
	
	public strangeCola(int colaCount) {
		super();
		this.colaCount = colaCount;
	}
	
	public void start() {
		queue.add("Sheldon");
		queue.add("Leonard");
		queue.add("Volovitc");
		queue.add("Kutrapalli");
		queue.add("Penny");
		
		for(int i = 0; i<colaCount; i++) {
			String drunk = queue.poll();
			
			queue.add(drunk);
			queue.add(drunk);
		}
		
		System.out.println(queue); 
		
	}
	
	
}
