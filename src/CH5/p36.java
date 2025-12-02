import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

class java_3
{
	public static void main(String[] args) throws IOException
	{
		FileReader fr = new FileReader("test1.txt");
		BufferedReader br = new BufferedReader(fr);

		String str1 = br.readLine();
		String str2 = br.readLine();

		System.out.println("寫入到檔案中的兩個字串是");
		System.out.println(str1);
		System.out.println(str2);

		br.close();
	}
}