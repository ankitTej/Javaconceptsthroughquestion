public class Lengthofstringwithoutusinglengthfun {

	public static void main(String[] args) {
		String name="Abhinav";
		//System.out.println(name.length());
		int count=0;
		char[] nam=name.toCharArray();
		for(char data:nam) {
			
			count++;
			
		}
		System.out.println(count);
	}

}
