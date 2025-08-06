package BufferedReader;

import java.io.IOException;
import java.io.InputStreamReader;

public class UsingInputStreamReader {
	public static void main (String[]args) {
		
		try {
			InputStreamReader reader = new InputStreamReader(System.in);
			int data;
			data=reader.read();
			System.out.println(data);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
//      In  These if we give output 10 we will get 49
//      Because It will print asci values
        