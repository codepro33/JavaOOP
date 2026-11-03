import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		findRepeatanceFreq frq = new findRepeatanceFreq();
        strangeCola cola = new strangeCola(2);
        
        cola.start();
        
		arrayPrinter();
		
		
		
		
		System.out.println("Enter some text");
		String text = sc.nextLine();
		
		frq.inputText(text);
		
		
		
		
		
	}
	
	public static void arrayPrinter() {
		ArrayList<Integer> list = new ArrayList<>();
		Random rand = new Random();
		
		for(int i = 0; i < 10; i++) {
			list.add(rand.nextInt(100));
		}
				
		System.out.println(list);
		
		list.remove(0);
		list.remove(list.size()-1);
		list.remove(list.size()-1);
		
		System.out.println(list);
		
	}

}
