package BufferedReader;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class UsingBufferedReader {
	public static void main (String[]args) {
		try {
			InputStreamReader reader=new InputStreamReader(System.in);
			BufferedReader br = new BufferedReader(reader);
			String data;
			data=br.readLine();
			System.out.println(data);
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}

}
