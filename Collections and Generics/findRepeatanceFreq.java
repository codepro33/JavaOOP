import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class findRepeatanceFreq implements Comparable<findRepeatanceFreq>{
    private char letter;
    private double frequency;
	
    List<findRepeatanceFreq> list = new ArrayList<>();
	
	public findRepeatanceFreq(char letter, double frequency) {
		this.letter = letter;
		this.frequency = frequency;
	}
	
	public findRepeatanceFreq() {

	}
	
	public void inputText(String text) {
	    int[] arr = new int[26];
		
		for(int i=0; i<arr.length;i++) {
			arr[i]=(int) Math.random();
		}
		
		char[] chArr = text.toCharArray();
		
		for(char character: chArr) {
			
			if(character>='a' && character<='z') {
				int pos = character-'a';
				arr[pos]++;
			}
		}
		
		double sum = 0;
		
		for(double nums: arr) {
			sum+=nums;
		}
		
		for(int i = 0; i<arr.length; i++) {
			double frequency = arr[i]/sum;
			char letter = (char) (i+'a');
			list.add(new findRepeatanceFreq(letter,frequency)); 
		}
		
		Collections.sort(list);
		
		for(int i =list.size()-1 ; i>=0;i--) {
		System.out.println(list.get(i).toString());
		}
	}

	
	
	
	@Override
	public String toString() {
		return "letter=" + letter + ", frequency=" + String.format("%.2f", frequency);
	}

	@Override
	public int compareTo(findRepeatanceFreq other) {
		return Double.compare(this.frequency, other.frequency);
		
	}
	
}
